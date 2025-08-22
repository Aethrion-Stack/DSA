import java.util.*;

class DisjointSet {
    int[] parent;
    int[] rank;

    public DisjointSet(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    public int find(int u) {
        if (parent[u] == u) {
            return u;
        }
        parent[u] = find(parent[u]); // path compression
        return parent[u];
    }

    public boolean unionByRank(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if (pu == pv)
            return false; // already in same set

        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        } else if (rank[pv] < rank[pu]) {
            parent[pv] = pu;
        } else {
            parent[pv] = pu;
            rank[pu]++;
        }
        return true; // union done
    }
}

class Solution7 {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();  
        DisjointSet ds = new DisjointSet(n);  // Initialize Disjoint Set for n accounts
        HashMap<String, Integer> emailToIndex = new HashMap<>();  // Map each email to its account index

        // Step 1: Union accounts that share at least one common email
        for (int i = 0; i < n; i++) {
            List<String> acct = accounts.get(i);
            for (int j = 1; j < acct.size(); j++) { // start from 1 to skip the account name
                String email = acct.get(j);
                
                if (emailToIndex.containsKey(email)) {
                    // If email already exists, merge current account with previous account containing the same email
                    ds.unionByRank(i, emailToIndex.get(email));
                } else {
                    // If email is seen for the first time, map it to the current account index
                    emailToIndex.put(email, i);
                }
            }
        }

        // Step 2: Create an array of lists to store emails for each parent account
        ArrayList<String>[] mergedMail = new ArrayList[n];
        for (int i = 0; i < n; i++) mergedMail[i] = new ArrayList<>();

        // Step 3: Assign each email to the ultimate parent account
        for (Map.Entry<String, Integer> entry : emailToIndex.entrySet()) {
            String email = entry.getKey();
            int parentIndex = ds.find(entry.getValue());  // find the representative parent of this account
            mergedMail[parentIndex].add(email);           // group emails under their parent account
        }

        // Step 4: Build the final merged accounts
        List<List<String>> mergedAccounts = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (mergedMail[i].size() == 0) continue;     // skip empty accounts
            
            Collections.sort(mergedMail[i]);            // sort emails alphabetically
            
            List<String> account = new ArrayList<>();
            account.add(accounts.get(i).get(0));        // add account name first
            account.addAll(mergedMail[i]);              // add all grouped emails
            
            mergedAccounts.add(account);                // add to final result
        }

        return mergedAccounts;                          // return merged accounts
    }
}
