class Node
{
    int data;
    Node left;
    Node right;

Node(int data)
{
    this.data=data;
}
}

public class Ordertraversal
{static void preorder(Node root)
{
if(root==null)
	return;
System.out.println(root.data);
System.out.println(root.left.data);
System.out.println(root.right.data);
}
static void inorder(Node root)
{
if(root==null)
	return;
System.out.println(root.left.data);
System.out.println(root.data);

System.out.println(root.right.data);
}
static void postorder(Node root)
{
if(root==null)
	return;

System.out.println(root.left.data);
System.out.println(root.right.data);
System.out.println(root.data);
}
	public static void main(String[] args) {
Node root=new Node(10);
root.left=new Node(20);
root.right=new Node(30);
System.out.println("Preorder traversal");
preorder(root);
System.out.println("Postorder traversal");
postorder(root);
System.out.println("Inorder traversal");
inorder(root);

	}
}