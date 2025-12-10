package org.example.services;

import java.util.logging.Logger;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.example.model.Comment;
import org.springframework.stereotype.Service;

@Service
public class CommentService {

    private static final Log log = LogFactory.getLog(CommentService.class);
    private Logger logger = Logger.getLogger(CommentService.class.getName());

    public void publishComment(Comment comment){
        logger.info("Publishing comment: " + comment.getText());
    }

}
