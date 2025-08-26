import java.util.*;
public class BinaryTreesYT {
    
    static class node{
        int data;
        node left;
        node right;
        node (int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

static class Binarytree{
    static int idx=-1;
    public static node buildtree(int nodes[]){
      idx++;
      if (nodes[idx] == -1) {
        return null;
      }

      node newNode = new node(nodes[idx]);
      newNode.left = buildtree(nodes);
      newNode.right = buildtree(nodes);

      return newNode;
    }
}

public static void Preorder(node root){

    if(root == null){
      //  System.out.print("-1"+" ");
        return;
    }
    System.out.print(root.data+" ");
    Preorder(root.left);
    Preorder(root.right);
}

public static void Postorder(node root){
    if(root == null){
       // System.out.print("-1"+" ");
        return;
    }
    Postorder(root.left);
    Postorder(root.right);
    System.out.print(root.data+" ");
}

public static void Inorder(node root){
    if(root == null){
       // System.out.print("-1"+" ");
        return;
    }

    Inorder(root.left);
    System.out.print(root.data+" ");
    Inorder(root.right);
}

public static void levelorder(node root){
    if(root == null){
        return;
    }
    Queue<node> q = new LinkedList<>();
    q.add(root);
    q.add(null);

    while(!q.isEmpty()){
        node currNode = q.remove();

        if(currNode == null){
            System.out.println();
            if(q.isEmpty()){
                break;
            }
            else{
                q.add(null);
            }
        }
        else{
            System.out.print(currNode.data+" ");
            if(currNode.left!=null){
                q.add(currNode.left);
            }
            if(currNode.right!=null){
                q.add(currNode.right);
            }
        }
    }
}

    public static void main(String[] args) {
        int nodes[] = {30,20,10,-1,15,-1,-1,25,23,-1,-1,-1,39,35,-1,-1,42,-1,-1};
        Binarytree tree = new Binarytree();
        node root = tree.buildtree(nodes);

        System.out.println("Root = "+root.data);
        System.out.println("Preorder");
        Preorder(root);
        System.out.println("\nPostorder");
        Postorder(root);
        System.out.println("\nInorder");
        Inorder(root);
        System.out.println("\nLevelOrder");
        levelorder(root);

    }
}
