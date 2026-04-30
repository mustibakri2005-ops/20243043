package controller;

import model.Comment;
import model.Post;
import model.User;
import view.ConsolePostView;

public class PostController {
    private ConsolePostView view;

    public PostController(ConsolePostView view) {
        this.view = view;
    }

    public Post createPost(User author, String text) {
        return new Post(author, text);
    }

    public void addComment(Post post, User author, String text) {
        Comment comment = new Comment(author, text);
        post.addComment(comment);
    }

    public void displayPost(Post post) {
        view.displayPost(post);
    }
}
