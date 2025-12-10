package org.example.services;

import java.util.logging.Logger;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.example.model.Comment;
import org.springframework.stereotype.Service;

@Service
public class CommentService {

    private Logger logger = Logger.getLogger(CommentService.class.getName());       //obiect de tip logger care preia numele clasei din care se face apelul metodei (CommentService)

    public void publishComment(Comment comment){
        logger.info("Publishing comment: " + comment.getText());
    }

}
