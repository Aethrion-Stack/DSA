import os

def create_java_file():
    root_dir = os.path.dirname(os.path.abspath(__file__))  # Script location is root
    file_name = input("Enter Java filename (without .java): ").strip()

    if not file_name:
        print("Error: Filename cannot be empty.")
        return

    if any(c in file_name for c in r'\/:*?"<>|'):
        print("Error: Filename contains invalid characters.")
        return

    final_name = file_name + ".java"
    file_path = os.path.join(root_dir, final_name)

    if os.path.exists(file_path):
        print(f"File '{final_name}' already exists.")
        return

    template = f"""public class {file_name} {{
    public static void main(String[] args) {{
        // TODO: Write your code here
    }}
}}
"""

    try:
        with open(file_path, "w") as f:
            f.write(template)
        print(f"Java file created: {file_path}")
    except Exception as e:
        print(f"Error creating file: {e}")

if __name__ == "__main__":
    create_java_file()
