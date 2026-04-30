package model;

import java.util.ArrayList;
import java.util.List;

public class Post {
    private User author;
    private String text;
    private List<Comment> comments;

    public Post(User author, String text) {
        this.author = author;
        this.text = text;
        this.comments = new ArrayList<>();
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void addComment(Comment comment) {
        comments.add(comment);
    }

    public int getNumberOfComments() {
        return comments.size();
    }
}
