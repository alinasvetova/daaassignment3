import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class DSU {
    private final Map<String, String> parent = new HashMap<>();
    private final Map<String, Integer> rank = new HashMap<>();
    public int operationsCount = 0;

    public DSU(List<String> nodes) {
        for (String node : nodes) {
            parent.put(node, node);
            rank.put(node, 0);
        }
    }

    public String find(String i) {
        operationsCount++;

        if (parent.get(i).equals(i))
            return i;

        String root = find(parent.get(i));
        parent.put(i, root);
        return root;
    }

    public boolean union(String i, String j) {
        String rootI = find(i);
        String rootJ = find(j);

        if (!rootI.equals(rootJ)) {
            operationsCount++;

            int rankI = rank.get(rootI);
            int rankJ = rank.get(rootJ);

            if (rankI < rankJ) {
                parent.put(rootI, rootJ);
            } else if (rankJ < rankI) {
                parent.put(rootJ, rootI);
            } else {
                parent.put(rootJ, rootI);
                rank.put(rootI, rankI + 1);
            }
            return true;
        }
        return false;
    }
}