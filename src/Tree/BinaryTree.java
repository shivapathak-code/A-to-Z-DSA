package Tree;

import com.sun.source.tree.Tree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BinaryTree {
    static class TreeNode{
        int data;
        TreeNode left;
        TreeNode right;

        public TreeNode(int value)
        {
            this.data = value;
            this.left = null;
            this.right = null;

        }
    }

    public static TreeNode createTree(Scanner sc)
    {
        System.out.println("Enter the data ");
        int value = sc.nextInt();

        if(value == -1)
        {
            return null;
        }

        TreeNode root = new TreeNode(value);

        System.out.println("Going to the left of " + root.data);
        root.left = createTree(sc);

        System.out.println("Going to the right of " + root.data);
        root.right = createTree(sc);


        return root;


    }
    public static void levelOrderTraversal(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        Queue<TreeNode> q = new LinkedList<>();
        //initial condition
        q.offer(root);

        while (!q.isEmpty())
        {
            TreeNode front = q.poll();
            System.out.print(front.data + " ,");

            if(front.left != null)
            {
                q.offer(front.left);
            }
            if(front.right != null)
            {
                q.offer(front.right);
            }
        }
    }

    public static void modLOT(TreeNode root)
    {
        if(root == null)
        {
            return;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        q.offer(null);

        while(!q.isEmpty())
        {
            TreeNode front = q.poll();

            if(front == null)
            {
                System.out.println();
                //all child nodes are already inside the queue;
                //that's why we need to push a null seprator;
                //to indicate the end of finish of that child level
                if(!q.isEmpty())
                {
                    q.offer(null);
                }
            }
            else
            {

                System.out.print(front.data + " ,");

                if(front.left != null)
                {
                    q.offer(front.left);
                }
                if(front.right != null)
                {
                    q.offer(front.right);
                }
            }
        }
    }


    public static void inorderTraversal(TreeNode root)
    {
        if(root == null)
        {
            return;
        }

        // inorderTraversal == L N R;
        // left subtree == by recursion

        inorderTraversal(root.left);

        // current node ko consider kerna hain
        System.out.print(root.data + " ,");

        //right subtree == by recursion

        inorderTraversal(root.right);


    }


    public static void preorderTraversal(TreeNode root)
    {
        if(root == null)
        {
            return;
        }

        // preorderTraversal == N L R;

        // current node ko consider kerna hain
        System.out.print(root.data + " ,");
        // left subtree == by recursion

        preorderTraversal(root.left);

        //right subtree == by recursion

        preorderTraversal(root.right);


    }

    public static void postorderTraversal(TreeNode root)
    {
        if(root == null)
        {
            return;
        }

        // postorderTraversal ==  L R N;

        // left subtree == by recursion

        postorderTraversal(root.left);

        //right subtree == by recursion

        postorderTraversal(root.right);
        // current node ko consider kerna hain
        System.out.print(root.data + " ,");



    }

    public static int countLeafNode(TreeNode root)
    {
        if(root == null)
        {
            return 0;
        }

        int currNode = 0;
        //check  current node
        if(root.left == null && root.right == null)
        {
            currNode++;
        }

        int leftsubT = countLeafNode(root.left);

        int rightsubT = countLeafNode(root.right);

        int ans = currNode+leftsubT+rightsubT;

        return ans;
    }

    public static boolean searchEle(TreeNode root ,  int target)
    {
        if(root == null)
        {
            return false;
        }

        if(root.data == target)
        {
            return true;
        }

        boolean leftsubtree = searchEle(root.left , target);
        boolean rightsubtree = searchEle(root.right , target);

        boolean finalAns = leftsubtree || rightsubtree;

        return finalAns;

    }

    public int maxDepth(TreeNode root) {

        if(root == null)
        {
            return 0;

        }
        // ek case ham solve kerte hain
        // baki recursion sambhal lega;

        return 1+Math.max(maxDepth(root.left),maxDepth(root.right));

    }

    public int height(TreeNode root) {

        if(root == null)
        {
            return 0;

        }
        // ek case ham solve kerte hain
        // baki recursion sambhal lega;

        return 1+Math.max(height(root.left),height(root.right));

    }
    public int diameterOfBinaryTree(TreeNode root) {

        if(root == null)
        {
            return 0;
        }

        //ek case ham solve karenge baki recusion sambhal lega

        int LST = diameterOfBinaryTree(root.left);
        int RST = diameterOfBinaryTree(root.right);

        int MaincurrNode = (height(root.left)-1) + 2 + (height(root.right)-1); // isem ham node nhi edge ount ker rahe hain // tanhi ek kam liya hain -1;
        int ans = Math.max(LST , Math.max(RST , MaincurrNode));
        return ans;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        TreeNode root = createTree(sc);
       // System.out.println("pre Order Traversal");
        System.out.println("element find or not " + searchEle(root , 9));
        sc.close();
    }
}
