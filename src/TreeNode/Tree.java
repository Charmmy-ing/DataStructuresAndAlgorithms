package TreeNode;

import javax.swing.tree.TreeNode;

public class Tree {
    public static void main(String[] args) {
      /*
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode() {}
         *     TreeNode(int val) { this.val = val; }
         *     TreeNode(int val, TreeNode left, TreeNode right) {
         *         this.val = val;
         *         this.left = left;
         *         this.right = right;
         *     }
         * }

        class Solution {
            public List<Integer> preorderTraversal(TreeNode root) {
                List<Integer> result = new ArrayList<>();
                Stack<TreeNode> stack = new Stack<>();
                if (root == null) {
                    return result;
                }
                stack.push(root);
                while (!stack.isEmpty()) {
                    TreeNode node = stack.pop();
                    result.add(node.val);
                    if (node.right != null) {
                        stack.push(node.right);
                    }
                    if (node.left != null) {
                        stack.push(node.left);
                    }
                }
                return result;
                * ------------------------------
                * /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            public List<Integer> preorderTraversal(TreeNode root) {
                List<Integer> result = new ArrayList<>();
                Stack<TreeNode> stack = new Stack<>();
                if (root == null) {
                    return result;
                }
                stack.push(root);
                while (!stack.isEmpty()) {
                    TreeNode node = stack.pop();
                    result.add(node.val);
                    if (node.right != null) {
                        stack.push(node.right);
                    }
                    if (node.left != null) {
                        stack.push(node.left);
                    }
                }
                return result;

            }
        }
        /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            public List<Integer> postorderTraversal(TreeNode root) {
                Stack<TreeNode> stack = new Stack<>();
                List<Integer> result = new ArrayList<>();
                if (root == null) {
                    return result;
                }
                stack.push(root);
                while (!stack.isEmpty()) {
                    TreeNode cur = stack.pop();
                    result.add(cur.val);
                    if (cur.left != null) {
                        stack.push(cur.left);
                    }
                    if (cur.right != null) {
                        stack.push(cur.right);
                    }

                }
                Collections.reverse(result);
                return result;
            }
        }
        class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        if (root != null) {
            stack.push(root);
        }
        while (!stack.isEmpty()) {
            TreeNode cur = stack.peek();
            if (cur != null) {
                stack.pop();
                if (cur.right != null) {
                    stack.push(cur.right);
                }
                stack.push(cur);
                stack.push(null);
                if (cur.left != null) {
                    stack.push(cur.left);
                }
            } else {
                stack.pop();
                cur = stack.peek();
                stack.pop();
                list.add(cur.val);
            }
        }
        return list;
    }
}
----------------------------------------------
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        if (root != null) {
            stack.push(root);
        }
        while (!stack.isEmpty()) {
            TreeNode cur = stack.peek();
            if (cur != null) {
                stack.pop();
                if (cur.right != null) {
                    stack.push(cur.right);
                }
                stack.push(cur);
                stack.push(null);
                if (cur.left != null) {
                    stack.push(cur.left);
                }
            } else {
                stack.pop();
                cur = stack.peek();
                stack.pop();
                list.add(cur.val);
            }
        }
        return list;
    }
}-------------------------------------------------
       /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 ----------------------------------------------------------------
        class Solution {
            List<List<Integer>> list = new ArrayList<List<Integer>>();

            public List<List<Integer>> levelOrder(TreeNode root) {
                Treeresult(root);
                return list;
            }

            public void Treeresult(TreeNode root) {
                if (root == null) {
                    return;
                }
                Queue<TreeNode> que = new LinkedList<>();
                que.add(root);
                while (!que.isEmpty()) {
                    List<Integer> result = new ArrayList<>();
                    int len = que.size();
                    while (len > 0) {
                        TreeNode cur = que.poll();
                        result.add(cur.val);
                        if (cur.left != null) {
                            que.add(cur.left);
                        }
                        if (cur.right != null) {
                            que.add(cur.right);
                        }
                        len--;
                    }
                    list.add(result);
                }
            }
        }

       */
/*
        class Solution {
            List<List<Integer>> result = new LinkedList<>();
            public List<List<Integer>> levelOrderBottom(TreeNode root) {
                TreeN(root);
                return result;
            }

            public void TreeN(TreeNode root) {
                if (root == null) {
                    return;
                }
                Queue<TreeNode> que = new LinkedList<>();
                que.offer(root);
                // List<List<Integer>> rep = new ArrayList<>();
                while (!que.isEmpty()) {
                    int len = que.size();
                    List<Integer> list = new ArrayList<>();
                    while (len > 0) {
                        TreeNode cur = que.poll();
                        list.add(cur.val);
                        if (cur.left != null) {
                            que.offer(cur.left);
                        }
                        if (cur.right != null) {
                            que.offer(cur.right);
                        }
                        len--;
                    }
                    //rep.add(list);
                    //result.add(list);
                    result.addFirst(list);
                }

                // for (int i = rep.size() - 1; i >= 0; i--) result.add(rep.get(i));
                //Collections.reverse(result);

            }
        }
*/
        /*
        class Solution {
            public List<Integer> rightSideView(TreeNode root) {
                List<Integer> result = new LinkedList<>();
                if (root == null) {
                    return result;
                }
                Queue<TreeNode> que = new LinkedList<>();
                que.offer(root);
                while (!que.isEmpty()) {
                    int len = que.size();
                    while (len > 0) {
                        TreeNode cur = que.poll();
                        if (len == 1) {
                            result.add(cur.val);
                        }
                        if (cur.left != null) {
                            que.add(cur.left);
                        }
                        if (cur.right != null) {
                            que.add(cur.right);
                        }
                        len--;
                    }
                }
                return result;
            }
        }

         */
        /*
        class Solution {
            public List<Double> averageOfLevels(TreeNode root) {
                List<Double> result = new LinkedList<>();
                if (root == null) {
                    return result;
                }
                Queue<TreeNode> que = new LinkedList<>();
                que.offer(root);
                while (!que.isEmpty()) {
                    int len = que.size();
                    int size = len;
                    Double nums = 0.0;
                    while (len > 0) {
                        TreeNode cur = que.poll();
                        nums += cur.val;
                        if (cur.left != null) {
                            que.add(cur.left);
                        }
                        if (cur.right != null) {
                            que.add(cur.right);
                        }
                        len--;
                    }
                    result.add(nums / size);

                }
                return result;
            }
        }
        /*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};

        class Solution {
            public List<List<Integer>> levelOrder(Node root) {
                List<List<Integer>> result = new ArrayList<>();
                Queue<Node> que = new LinkedList<>();
                if (root == null) {
                    return result;
                }
                que.offer(root);
                while (!que.isEmpty()) {
                    int len = que.size();
                    List<Integer> list = new ArrayList();
                    for (int i = 0; i < len; i++) {
                        Node cur = que.poll();
                        list.add(cur.val);
                        List<Node> treeChild = new ArrayList<>();
                        treeChild = cur.children;
                        if (treeChild == null || treeChild.size() == 0) {
                            continue;
                        }
                        for (Node child : treeChild) {
                            que.offer(child);
                        }
                    }
                    result.add(list);
                }
                return result;
            }
        }
        /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            public List<Integer> largestValues(TreeNode root) {
                List<Integer> result = new ArrayList<>();
                Queue<TreeNode> que = new LinkedList<>();
                if (root == null) {
                    return result;
                }
                que.add(root);
                while (!que.isEmpty()) {
                    int len=que.size();
                    int max = Integer.MIN_VALUE;
                    while (len > 0) {
                        TreeNode cur = que.poll();
                        max = Math.max(max, cur.val);
                        if (cur.left != null) {
                            que.add(cur.left);
                        }
                        if (cur.right != null) {
                            que.add(cur.right);
                        }
                        len--;
                    }
                    result.add(max);
                }
                return result;
            }
        }
        /*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};


        class Solution {
            public Node connect(Node root) {
                Queue<Node> que = new LinkedList<>();
                Node cur = new Node();
                if (root == null) {
                    return root;
                }
                que.add(root);
                while (!que.isEmpty()) {
                    int len = que.size();
                    while (len > 0) {
                        cur = que.poll();
                        if (len == 1) {
                            cur.next = null;
                        } else {
                            cur.next = que.peek();
                        }
                        if (cur.left != null) {
                            que.add(cur.left);
                        }
                        if (cur.right != null) {
                            que.add(cur.right);
                        }
                        len--;
                    }
                }
                return root;
            }
        }
        /*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};

        class Solution {
            public Node connect(Node root) {
                Queue<Node> que = new LinkedList<>();
                Node cur = new Node();
                if (root == null) {
                    return null;
                }
                que.add(root);
                while (!que.isEmpty()) {
                    int len = que.size();
                    while (len > 0) {
                        cur = que.poll();
                        if (len == 1) {
                            cur.next = null;
                        } else {
                            cur.next = que.peek();
                        }
                        if (cur.left != null) {
                            que.add(cur.left);
                        }
                        if (cur.right != null) {
                            que.add(cur.right);
                        }
                        len--;
                    }
                }
                return root;
            }
        }
        /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            public int maxDepth(TreeNode root) {
                Queue<TreeNode> que = new LinkedList<>();
                int depth = 0;
                if (root == null) {
                    return depth;
                }
                que.add(root);

                while (!que.isEmpty()) {
                    int len = que.size();
                    while (len > 0) {
                        TreeNode cur = que.poll();
                        if (cur.left != null) {
                            que.add(cur.left);
                        }
                        if (cur.right != null) {
                            que.add(cur.right);
                        }
                        len--;
                    }
                    depth++;
                }
                return depth;
            }
        }
        /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            public int minDepth(TreeNode root) {
                Queue<TreeNode> que = new LinkedList<>();
                int depth = 0;
                if (root == null) {
                    return depth;
                }
                que.add(root);

                while (!que.isEmpty()) {
                    int len = que.size();
                    while (len > 0) {
                        TreeNode cur = que.poll();
                        if (cur.left == null && cur.right == null) {
                            return depth + 1;
                        }
                        if (cur.left != null) {
                            que.add(cur.left);
                        }
                        if (cur.right != null) {
                            que.add(cur.right);
                        }
                        len--;
                    }
                    depth++;
                }
                return depth;
            }
        }
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            public TreeNode invertTree(TreeNode root) {
                if (root == null) {
                    return null;
                }
                Queue<TreeNode> que = new LinkedList<>();
                que.offer(root);
                while (!que.isEmpty()) {
                    TreeNode temp = que.poll();
                    swap(temp);
                    if (temp.left != null) {
                        que.add(temp.left);
                    }
                    if (temp.right != null) {
                        que.add(temp.right);
                    }

                }
                return root;
            }

            public void swap(TreeNode root) {
                TreeNode temp = root.left;
                root.left = root.right;
                root.right = temp;
            }
        }
        class Solution {
    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftdepth = 0;
        int rightdepth = 0;
        TreeNode left = root.left;
        TreeNode right = root.right;
        while (left != null) {
            left = left.left;
            leftdepth++;
        }
        while (right != null) {
            right = right.right;
            rightdepth++;
        }
        if (rightdepth == leftdepth) {
            return (2 << leftdepth) - 1;
        }
        return countNodes(root.left) + countNodes(root.right) + 1;
    }
 class Solution {
    public boolean isBalanced(TreeNode root) {
        return getHight(root)!=-1;
    }
    public int getHight(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftHeight=getHight(root.left);
        if(leftHeight==-1){
            return -1;
        }
        int rightHeight=getHight(root.right);
        if(rightHeight==-1){
            return -1;
        }
        if(Math.abs(leftHeight-rightHeight)>1){
            return -1;
        }
        return Math.max(leftHeight,rightHeight)+1;
    }
         */
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
/*
        class Solution {
            public int findBottomLeftValue(TreeNode root) {
                Queue<TreeNode> que = new LinkedList<>();
                que.add(root);
                int res = 0;
                while (!que.isEmpty()) {
                    int len = que.size();
                    for (int i = 0; i < len; i++) {
                        TreeNode temp = que.poll();
                        if (i == 0) {
                            res = temp.val;
                        }
                        if (temp.left != null) {
                            que.offer(temp.left);
                        }
                        if (temp.right != null) {
                            que.offer(temp.right);
                        }
                    }
                }
                return res;
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 /*
        class Solution {
            public int sumOfLeftLeaves(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                int leftnums = sumOfLeftLeaves(root.left);
                int rightnums = sumOfLeftLeaves(root.right);
                int nums = 0;
                if (root.left != null && root.left.left == null && root.left.right == null) {
                    nums = root.left.val;
                }
                return nums + leftnums + rightnums;

            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 *
        class Solution {
            public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
                List<List<Integer>> result = new ArrayList<>();
                if (root == null) {
                    return result;
                }
                List<Integer> list = new ArrayList<>();
                pashdis(result, list, root, targetSum);
                return result;
            }

            public void pashdis(List<List<Integer>> result, List<Integer> list, TreeNode root, int targetSum) {
                list.add(root.val);
                if (root.left == null && root.right == null) {
                    if (targetSum - root.val == 0) {
                        result.add(new ArrayList<Integer>(list));
                    }
                    return;
                }
                if (root.left != null) {
                    pashdis(result, list, root.left, targetSum - root.val);
                    list.remove(list.size() - 1);
                }
                if (root.right != null) {
                    pashdis(result, list, root.right, targetSum - root.val);
                    list.remove(list.size() - 1);
                }
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            public boolean hasPathSum(TreeNode root, int targetSum) {
                if (root == null) {
                    return false;
                }
                targetSum -= root.val;
                if (root.left == null && root.right == null) {
                    return targetSum == 0;
                }
                if (root.left != null) {
                    boolean left = hasPathSum(root.left, targetSum);
                    if (left) {
                        return true;
                    }
                }
                if (root.right != null) {
                    boolean right = hasPathSum(root.right, targetSum);
                    if (right) {
                        return true;
                    }
                }
                return false;
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            Map<Integer, Integer> map;

            public TreeNode buildTree(int[] inorder, int[] postorder) {
                map = new HashMap<>();
                for (int i = 0; i < inorder.length; i++) {
                    map.put(inorder[i], i);
                }
                return Tree(inorder, 0, inorder.length, postorder, 0, postorder.length);
            }

            public TreeNode Tree(int[] inorder, int startInorder, int inorderIen, int[] postorder, int startPostorder,
                                 int postorderLen) {
                if (startInorder >= inorderIen || startPostorder >= postorderLen) {
                    return null;
                }
                int start = map.get(postorder[postorderLen - 1]);
                TreeNode root = new TreeNode(inorder[start]);
                int index = start - startInorder;
                root.left = Tree(inorder, startInorder, inorderIen, postorder, startPostorder, index + startPostorder);
                root.right = Tree(inorder, start + 1, inorderIen, postorder, startPostorder + index, postorderLen - 1);
                return root;
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            Map<Integer, Integer> map = new HashMap<>();

            public TreeNode buildTree(int[] preorder, int[] inorder) {
                for (int i = 0; i < inorder.length; i++) {
                    map.put(inorder[i], i);
                }
                return Tree(preorder, 0, preorder.length, inorder, 0, inorder.length);
            }

            public TreeNode Tree(int[] preorder, int preBegin, int preLen, int[] inorder, int inoBegin, int inoLen) {
                if (preBegin >= preLen || inoBegin >= inoLen) {
                    return null;
                }
                int midIndex = map.get(preorder[preBegin]);
                TreeNode node = new TreeNode(inorder[midIndex]);
                int leftlen = midIndex - inoBegin;
                node.left = Tree(preorder, preBegin + 1, leftlen + preBegin + 1, inorder, inoBegin, midIndex);
                node.right = Tree(preorder, preBegin + leftlen + 1, preLen, inorder, midIndex + 1, inoLen);
                return node;
            }
        }

 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            public TreeNode searchBST(TreeNode root, int val) {
                if (root == null || root.val == val) {
                    return root;
                }
                if (val < root.val) {
                    return searchBST(root.left, val);
                } else {
                    return searchBST(root.right, val);
                }
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            TreeNode max;

            public boolean isValidBST(TreeNode root) {
                if (root == null) {
                    return true;
                }
                boolean left = isValidBST(root.left);
                if (!left) {
                    return false;
                }
                if (max != null && root.val <= max.val) {
                    return false;
                }
                max = root;
                boolean right = isValidBST(root.right);
                return right;
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
        class Solution {
            TreeNode pre;
            int result=Integer.MAX_VALUE;
            public int getMinimumDifference(TreeNode root) {
                if(root==null){
                    return 0;
                }
                get(root);
                return result;
            }
            public void get(TreeNode root){
                if(root==null){
                    return;
                }
                get(root.left);
                if(pre!=null){
                    result=Math.min(result,root.val-pre.val);
                }
                pre=root;
                get(root.right);
            }
        }

 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            ArrayList<Integer> list;
            int maxcount;
            int count;
            TreeNode pre;

            public int[] findMode(TreeNode root) {
                list = new ArrayList<>();
                maxcount = 0;
                count = 0;
                pre = null;
                find(root);
                int[] res = new int[list.size()];
                for (int i = 0; i < list.size(); i++) {
                    res[i] = list.get(i);
                }
                return res;
            }

            public void find(TreeNode root) {
                if (root == null) {
                    return;
                }
                find(root.left);
                int value = root.val;
                if (pre != null && value == pre.val) {
                    count++;
                } else {
                    count = 1;
                }
                if (count > maxcount) {
                    list.clear();
                    list.add(value);
                    maxcount = count;
                } else if (count == maxcount) {
                    list.add(value);
                }
                pre = root;
                find(root.right);
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }

        class Solution {
            public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
                if (root == null || root == p || root == q) {
                    return root;
                }
                TreeNode left = lowestCommonAncestor(root.left, p, q);
                TreeNode right = lowestCommonAncestor(root.right, p, q);
                if (left == null && right == null) {
                    return null;
                } else if (left == null && right != null) {
                    return right;
                } else if (left != null && right == null) {
                    return left;
                } else {
                    return root;
                }
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }


        class Solution {
            public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
                if (root.val > p.val && root.val > q.val) {
                    return lowestCommonAncestor(root.left, p, q);
                }
                if (root.val < p.val && root.val < q.val) {
                    return lowestCommonAncestor(root.right, p, q);
                }
                return root;
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
        class Solution {
            public TreeNode insertIntoBST(TreeNode root, int val) {
                if (root == null) {
                    return new TreeNode(val);
                }
                if (root.val < val) {
                    root.right = insertIntoBST(root.right, val);
                } else if (root.val > val) {
                    root.left = insertIntoBST(root.left, val);
                }
                return root;
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            public TreeNode deleteNode(TreeNode root, int key) {
                if (root == null) {
                    return null;
                }
                if (root.val < key) {
                    root.right = deleteNode(root.right, key);
                } else if (root.val > key) {
                    root.left = deleteNode(root.left, key);
                } else {
                    if (root.left == null) {
                        return root.right;
                    }
                    if (root.right == null) {
                        return root.left;
                    }
                    TreeNode cur = root.right;
                    while (cur.left != null) {
                        cur = cur.left;
                    }
                    root.val = cur.val;
                    root.right = deleteNode(root.right, cur.val);
                }
                return root;
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            public TreeNode trimBST(TreeNode root, int low, int high) {
                if (root == null) {
                    return null;
                }
                if (root.val < low) {
                    return trimBST(root.right, low, high);
                }
                if (root.val > high) {
                    return trimBST(root.left, low, high);
                }
                root.left = trimBST(root.left, low, high);
                root.right = trimBST(root.right, low, high);
                return root;
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }

        class Solution {
            public TreeNode sortedArrayToBST(int[] nums) {
                return sort(nums, 0, nums.length - 1);
            }

            public TreeNode sort(int[] nums, int left, int right) {
                if (left > right) {
                    return null;
                }
                int mid = left + ((right - left) >> 1);
                TreeNode root = new TreeNode(nums[mid]);
                root.left = sort(nums, left, mid - 1);
                root.right = sort(nums, mid + 1, right);
                return root;
            }
        }
 /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
        class Solution {
            int sum;

            public TreeNode convertBST(TreeNode root) {
                sum = 0;
                BST(root);
                return root;
            }

            public void BST(TreeNode root) {
                if (root == null) {
                    return;
                }
                BST(root.right);
                sum += root.val;
                root.val = sum;
                BST(root.left);

            }
        }
 class Solution {
 List<List<Integer>> result = new LinkedList<>();
 LinkedList<Integer> path = new LinkedList<>();

 public List<List<Integer>> combine(int n, int k) {
 resultcombine(n, k, 1);
 return result;
 }

 public void resultcombine(int n, int k, int startIndex) {
 if (path.size() == k) {
 result.add(new LinkedList<Integer>(path));
 return;
 }
 for (int i = startIndex; i <= n - k + 1 + path.size(); i++) {
 path.add(i);
 resultcombine(n, k, i + 1);
 path.removeLast();
 }
 }
 }
 class Solution {
 List<String> result = new LinkedList<>();

 public List<String> letterCombinations(String digits) {
 if (digits == null || digits.length() == 0) {
 return result;
 }
 String[] numstr = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
 let(digits, numstr, 0);
 return result;
 }
 StringBuilder str = new StringBuilder();
 public void let(String digits, String[] numstr, int startIndex) {
 if (startIndex == digits.length()) {
 result.add(str.toString());
 return;
 }
 String temp = numstr[digits.charAt(startIndex) - '0'];
 for (int i = 0; i < temp.length(); i++) {
 str.append(temp.charAt(i));
 let(digits, numstr, startIndex + 1);
 str.deleteCharAt(str.length() - 1);
 }
 }
 }
 class Solution {
 List<List<Integer>> result = new LinkedList<>();
 List<Integer> path = new LinkedList<>();

 public List<List<Integer>> combinationSum3(int k, int n) {
 com(k, n, 1, 0);
 return result;
 }

 public void com(int k, int n, int startIndex, int sum) {
 if (sum > n) {
 return;
 }
 if (path.size() > k) {
 return;
 }
 if (sum == n && path.size() == k) {
 result.add(new LinkedList<>(path));
 return;
 }
 for (int i = startIndex; i <= 9-k+path.size()+1; i++) {
 path.add(i);
 sum += i;
 com(k, n, i + 1, sum);
 sum -= i;
 path.removeLast();
 }
 }
 }
 class Solution {
 public List<List<Integer>> combinationSum(int[] candidates, int target) {
 List<List<Integer>> result = new ArrayList<>();
 Arrays.sort(candidates);
 comathe(result, new ArrayList(), candidates, target, 0, 0);
 return result;
 }

 public void comathe(List<List<Integer>> result, List<Integer> path, int[] candidates, int target, int sum,
 int index) {
 if (sum == target) {
 result.add(new ArrayList<>(path));
 return;
 }
 for (int i = index; i < candidates.length; i++) {
 if (sum + candidates[i] > target) {
 break;
 }
 path.add(candidates[i]);
 comathe(result, path, candidates, target, sum + candidates[i], i);
 path.remove(path.size() - 1);
 }
 }
 }
 class Solution {
 List<Integer> path = new ArrayList<>();
 List<List<Integer>> result = new ArrayList<>();
 boolean[] tool;
 int sum;

 public List<List<Integer>> combinationSum2(int[] candidates, int target) {
 tool = new boolean[candidates.length];
 Arrays.fill(tool, false);
 Arrays.sort(candidates);
 comcon(candidates, target, 0);
 return result;
 }

 public void comcon(int[] candidates, int target, int startIndex) {
 if (sum == target) {
 result.add(new ArrayList<>(path));
 return;
 }
 for (int i = startIndex; i < candidates.length; i++) {
 if (sum + candidates[i] > target) {
 break;
 }
 if (i > 0 && candidates[i] == candidates[i - 1] && !tool[i - 1]) {
 continue;
 }
 tool[i] = true;
 sum += candidates[i];
 path.add(candidates[i]);
 comcon(candidates, target, i + 1);
 tool[i] = false;
 sum -= candidates[i];
 path.remove(path.size() - 1);
 }
 }
 }
 import java.util.ArrayList;
 import java.util.List;
 import java.util.Scanner;

 public class Main{
 List<List<Integer>> result=new ArrayList<>();
 List<Integer> path=new ArrayList<>();

 public void dfs(int[][] graph,int x,int n){
 if(x==n){
 result.add(new ArrayList<>(psth));
 return;
 }
 for(int i=1;i<=n;i+=){
 if(graph[x][i]==1){
 path.add(i);
 dfs(graph,i,n);
 path.remove(path.size()-1);
 }
 }
 }
 }
 public void main(String[] args){
 Scanner scanner=new Scanner(System.in);
 int n=scanner.nextInt();
 int m=scanner.nextInt();

 int[][]graph=new int[n+1][n+1];
 for(int i=0;i<m;i++){
 int s=scanner.nextInt();
 int j=scanner.nextInt();
 graph[s][j]=1;
 }
 path.add(1);
 dfs(graph,1,n);
 if(result.isEmpty()){
 System.out.println(-1);
 }
 for(List<Integer> pa:result{
 for(int i=0;i<pa.size()-1;i++){
 System.out.println(pa.get(i)+" ");
 }
 System.out.println(pa.get(pa.size()-1+''))
 }
 }
 */


            }

}
