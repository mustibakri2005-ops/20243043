import controller.PostController;
import model.Post;
import model.User;
import view.ConsolePostView;

public class Main {
    public static void main(String[] args) {
        ConsolePostView view = new ConsolePostView();
        PostController controller = new PostController(view);

        User postAuthor = new User("Hassan");
        User commentAuthor = new User("Omar");

        Post post = controller.createPost(postAuthor, "YOLO!");

        controller.displayPost(post);

        System.out.println();
        System.out.println("After adding a comment ->");

        controller.addComment(post, commentAuthor, "widsom :D");
        controller.displayPost(post);
    }
}
