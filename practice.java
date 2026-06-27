public class practice {
    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static int Height(Node root){
        if(root == null){
            return 0;
        }
        int leftt = Height(root.left);
        int rightt = Height(root.right);
        int max = Math.max(leftt,rightt) + 1;
        return max;
    }

    public static int countNodes(Node root){
        if(root == null){
            return 0;
        }
        int leftt = countNodes(root.left);
        int rightt = countNodes(root.right);
        int total = leftt + rightt + 1;
        return total;
    }

    public static int sumNodes(Node root){
        if(root == null){
            return 0;
        }
        int leftt = sumNodes(root.left);
        int rightt = sumNodes(root.right);
        int total = leftt + rightt + root.data;
        return total;
    }

    public static int Diameter1(Node root){
        if(root == null){
            return 0;
        }

        int leftt = Diameter1(root.left);
        int rightt = Diameter1(root.right);
        int diam = Height(root.left) + Height(root.right) + 1;
        int maxDiam = Math.max(Math.max(leftt,rightt),diam);
        return maxDiam;
    }

    public static class info {
        int ht;
        int diam;

        public info(int ht,int diam){
            this.ht = ht;
            this.diam = diam;
        }
    }

    public static info Diameter2(Node root){
        if(root == null){
            info ans = new info(0,0);
            return ans;
        }

        info leftt = Diameter2(root.left);
        info rightt = Diameter2(root.right);
        int maxDiam = Math.max(Math.max(leftt.diam, rightt.diam), leftt.ht + rightt.ht + 1);
        int maxHeight = Math.max(leftt.ht + 1, rightt.ht + 1);
        return new info(maxHeight, maxDiam);
    }


    public static void main(String[] args) {
        Node newNode = new Node(5);
        newNode.left = new Node(10);
        newNode.right = new Node(15);
        newNode.left.left = new Node(20);
        newNode.left.right = new Node(25);
        newNode.left.left.left = new Node(40);
        newNode.left.left.right = new Node(45);
        newNode.right.left = new Node(30);
        newNode.right.right = new Node(35);
        newNode.right.left.left = new Node(50);

        System.out.println(Diameter2(newNode).diam);

    }


}
