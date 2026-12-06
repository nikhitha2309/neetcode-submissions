public class Codec {

    int index = 0;

    public String serialize(TreeNode root) {
        List<Integer> arr = new ArrayList<>();
        convert(root,arr);
        return arr.toString();
    }

    private void convert(TreeNode node, List<Integer> arr) {
        if (node == null) {
            arr.add(null);
            return;
        }

        arr.add(node.val);

        convert(node.left, arr);
        convert(node.right, arr);
    }

    public TreeNode deserialize(String data) {
        if (data.equals("[]")) {
            return null;
        }

        data = data.substring(1, data.length() - 1);
        String[] arr = data.split(", ");
        Integer[] nums = new Integer[arr.length];

        for (int i = 0; i < arr.length; i++) {
            nums[i] = arr[i].equals("null")
                    ? null
                    : Integer.parseInt(arr[i]);
        }
        index = 0 ;
        return generateTree(nums);
    }

    private TreeNode generateTree(Integer[] arr) {
        if (index >= arr.length ) {
            return null;
        }

        
        Integer val = arr[index];
        index ++;
        if(val == null){
            return null;
        }

        TreeNode node = new TreeNode(val);
        node.left = generateTree( arr);
        node.right = generateTree(arr);

        return node;
    }
}