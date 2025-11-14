package fr.jordan.formation.blog.controller;

import fr.jordan.formation.blog.mapper.PostMapper;
import fr.jordan.formation.blog.model.Post;
import fr.jordan.formation.blog.persistence.PostEO;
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


@Path("/post")
public class PostController {

    @Inject
    EntityManager em;

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Post getTicket(@PathParam("id") int id) {
        // Post post = tickets.get(id);

        PostEO postEO = em.find(PostEO.class, (long)id);
        Post post = PostMapper.PostEOToPost(postEO);

        return post;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    @Transactional
    public String createTicket(Post post) {
        if (post == null) {
            return "missing post body";
        }

        if (post.getTitle() == null || post.getTitle().isBlank()) {
            return "missing title parameters";
        }

        if (post.getContent() == null || post.getContent().isBlank()){
            return "missing content parameters";
        }

        PostEO new_PostEO = PostMapper.PostToPostEO(post);
        em.persist(new_PostEO);

        return "Post created successfully";
    }


    @DELETE
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    @Transactional
    public String deleteTicket(@PathParam("id") int id) {
        // tickets.remove(id);
        PostEO PostEO_remove = em.find(PostEO.class, (long)id);
        em.remove(PostEO_remove);

        return "Ticket delete successfully";
    }

    
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    @Transactional
    public String modifyTicket(Post modify_post) {
        if (modify_post == null) {
            return "missing post body";
        }

        if (modify_post.getId() < 0) {
            return "missing id";
        }

        PostEO postEO = em.find(PostEO.class, (long)modify_post.getId());

        if (postEO == null) {
            return "id not exist";
        }

        if (modify_post.getTitle() != null) {
            postEO.setTitle(modify_post.getTitle());
        }

        if (modify_post.getContent() != null) {
            postEO.setContent(modify_post.getContent());
        }

        return "Post modified successfully";
    }

}
