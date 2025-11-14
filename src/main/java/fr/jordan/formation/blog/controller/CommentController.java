package fr.jordan.formation.blog.controller;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

import fr.jordan.formation.blog.mapper.CommentMapper;
import fr.jordan.formation.blog.model.Comment;
import fr.jordan.formation.blog.persistence.CommentEO;
import fr.jordan.formation.blog.persistence.PostEO;

import java.util.ArrayList;


@Path("/comment")
public class CommentController {

    @Inject
    EntityManager em;

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Comment getComment(@PathParam("id") int id) {
        CommentEO commentEO = em.find(CommentEO.class, (long)id);
        if (commentEO == null) {
            return null;
        }
        Comment comment = CommentMapper.CommentEOToComment(commentEO);
        return comment;
    }


    @GET
    @Path("/post/{postId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Comment> getCommentsByPost(@PathParam("postId") int postId) {
        PostEO postEO = em.find(PostEO.class, (long)postId);
        if (postEO == null || postEO.getComments() == null) {
            return new ArrayList<>();
        }
        
        List<Comment> comments = new ArrayList<>();
        for (CommentEO commentEO : postEO.getComments()) {
            comments.add(CommentMapper.CommentEOToComment(commentEO));
        }
        return comments;
    }


    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    @Transactional
    public String createComment(Comment comment) {
        if (comment == null) {
            return "missing comment body";
        }

        if (comment.getContent() == null || comment.getContent().isBlank()) {
            return "missing content parameter";
        }

        if (comment.getPostId() <= 0) {
            return "missing or invalid postId parameter";
        }

        PostEO postEO = em.find(PostEO.class, (long)comment.getPostId());
        if (postEO == null) {
            return "post not found";
        }

        CommentEO new_CommentEO = CommentMapper.CommentToCommentEO(comment);
        new_CommentEO.setPost(postEO);
        em.persist(new_CommentEO);

        return "Comment created successfully";
    }

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    @Transactional
    public String deleteComment(@PathParam("id") int id) {
        CommentEO commentEO_remove = em.find(CommentEO.class, (long)id);
        if (commentEO_remove == null) {
            return "comment not found";
        }
        em.remove(commentEO_remove);

        return "Comment deleted successfully";
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    @Transactional
    public String modifyComment(Comment modify_comment) {
        if (modify_comment == null) {
            return "missing comment body";
        }

        if (modify_comment.getId() == 0) {
            return "missing or invalid id";
        }

        CommentEO commentEO = em.find(CommentEO.class, (long)modify_comment.getId());

        if (commentEO == null) {
            return "comment not found";
        }

        if (modify_comment.getContent() != null && !modify_comment.getContent().isBlank()) {
            commentEO.setContent(modify_comment.getContent());
        }

        return "Comment modified successfully";
    }

}
