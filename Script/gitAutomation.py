import subprocess
import os

print("Git Automation Script Running")

def find_file(name):
    matches = []
    for root, dirs, files in os.walk("."):
        if name in files:
            matches.append(os.path.join(root, name))
    return matches


def stage_tag_commit_push(file_path, status_type):
    file_name = os.path.basename(file_path)

    # Tag based on type
    if status_type == "added":
        tag = f"Added {file_name}"
    elif status_type == "updated":
        tag = f"Updated {file_name}"
    elif status_type == "deleted":
        tag = f"Deleted {file_name}"
    else:
        tag = f"Updated {file_name}"

    try:
        if status_type == "deleted":
            subprocess.run(["git", "rm", file_path], check=True)
        else:
            subprocess.run(["git", "add", file_path], check=True)

        subprocess.run(["git", "commit", "-m", tag], check=True)
        print(f"Committed: {file_name} -> {tag}")

        push()
    except subprocess.CalledProcessError as e:
        print(f"Git error: {e}")


def commit_single_file():
    name = input("Enter file name to commit (example: Main.java): ").strip()

    matches = find_file(name)
    if not matches:
        print("File not found in the project tree")
        return

    if len(matches) > 1:
        print("Multiple files found:")
        for i, m in enumerate(matches):
            print(f"{i + 1}. {m}")
        idx = int(input("Choose file number: "))
        file_path = matches[idx - 1]
    else:
        file_path = matches[0]

    file_name = os.path.basename(file_path)

    # Detect whether new, updated or deleted
    status_output = subprocess.run(
        ["git", "status", "--porcelain"],
        capture_output=True,
        text=True
    ).stdout

    status_type = "updated"
    for line in status_output.splitlines():
        if file_path.replace("./", "") in line:
            code = line[:2].strip()
            if code == "??":
                status_type = "added"
            elif code == "D":
                status_type = "deleted"
            else:
                status_type = "updated"
            break

    stage_tag_commit_push(file_path, status_type)


def commit_all_individually():
    try:
        result = subprocess.run(
            ["git", "status", "--porcelain", "-z"],
            capture_output=True,
            text=True,
            check=True
        )

        entries = result.stdout.split("\0")
        if not entries or result.stdout.strip() == "":
            print("No changes to commit")
            return

        for entry in entries:
            if not entry.strip():
                continue

            status = entry[0:2]
            file_path = entry[3:]

            if not file_path:
                continue

            if status.strip() == "D":
                stage_tag_commit_push(file_path, "deleted")
            else:
                if status.strip() == "??":
                    stage_tag_commit_push(file_path, "added")
                else:
                    stage_tag_commit_push(file_path, "updated")

    except subprocess.CalledProcessError as e:
        print("Git error:", e)


def push():
    try:
        branch = subprocess.run(
            ["git", "rev-parse", "--abbrev-ref", "HEAD"],
            capture_output=True,
            text=True,
            check=True
        ).stdout.strip()

        subprocess.run(["git", "push", "origin", branch], check=True)

        print(f"Pushed to branch {branch}")
    except subprocess.CalledProcessError as e:
        print("Push failed:", e)


if __name__ == "__main__":
    while True:
        print("\nGit Automation Options")
        print("1. Stage, tag, commit, push a single file")
        print("2. Stage, tag, commit, push all files individually")
        print("3. Exit")

        choice = input("Enter choice (1, 2, 3): ")

        if choice == "1":
            commit_single_file()
        elif choice == "2":
            commit_all_individually()
        elif choice == "3":
            print("Exiting")
            break
        else:
            print("Invalid choice")
