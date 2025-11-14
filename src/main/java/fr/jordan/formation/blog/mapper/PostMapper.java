package fr.jordan.formation.blog.mapper;

import java.util.ArrayList;
import java.util.List;

import fr.jordan.formation.blog.model.Comment;
import fr.jordan.formation.blog.model.Post;
import fr.jordan.formation.blog.persistence.PostEO;

public class PostMapper {
    
    public static Post PostEOToPost(PostEO postEO){
        Post post = new Post();
        
        post.setId(postEO.getId().intValue());
        post.setTitle(postEO.getTitle());
        post.setContent(postEO.getContent());
        
        if (postEO.getComments() != null) {
            List<Comment> comments = new ArrayList<>();
            for (var commentEO : postEO.getComments()) {
                comments.add(CommentMapper.CommentEOToComment(commentEO));
            }
            post.setComments(comments);
        }
        
        return post;
    }

    public static PostEO PostToPostEO(Post post){
        PostEO postEO = new PostEO();

        postEO.setTitle(post.getTitle());
        postEO.setContent(post.getContent());
        // postEO.setCommentsIds(post.getCommentIds);

        return postEO;
    }

}
