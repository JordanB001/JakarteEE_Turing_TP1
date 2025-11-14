package fr.jordan.formation.blog.mapper;

import fr.jordan.formation.blog.model.Comment;
import fr.jordan.formation.blog.persistence.CommentEO;

public class CommentMapper {
    
    public static Comment CommentEOToComment(CommentEO commentEO){
        Comment comment = new Comment();
        
        comment.setId(commentEO.getId().intValue());
        comment.setContent(commentEO.getContent());
        if (commentEO.getPost() != null) {
            comment.setPostId(commentEO.getPost().getId().intValue());
        }
        return comment;
    }

    public static CommentEO CommentToCommentEO(Comment comment){
        CommentEO commentEO = new CommentEO();

        commentEO.setContent(comment.getContent());

        return commentEO;
    }

}

