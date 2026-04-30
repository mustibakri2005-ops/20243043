package view;

import model.Comment;
import model.Post;

public class ConsolePostView {
    public void displayPost(Post post) {
        System.out.println(post.getAuthor().getName() + " posted : " + post.getText());
        System.out.println("number of comments : " + post.getNumberOfComments());

        for (Comment comment : post.getComments()) {
            System.out.println(comment.getAuthor().getName() + " commented : " + comment.getText());
        }
    }
}
