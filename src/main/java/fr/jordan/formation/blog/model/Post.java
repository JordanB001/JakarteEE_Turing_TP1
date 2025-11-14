package fr.jordan.formation.blog.model;

public class Post {

    private int id;
    private String title;
    private String content;
    private java.util.List<Comment> comments;

    public java.util.List<Comment> getComments() {
        return comments;
    }
    public void setComments(java.util.List<Comment> comments) {
        this.comments = comments;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

}
