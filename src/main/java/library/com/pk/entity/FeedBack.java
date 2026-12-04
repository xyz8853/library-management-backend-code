package library.com.pk.entity;

import java.time.LocalDateTime;

public class FeedBack {
	   private Long feedbackId;

	    private String subject;

//	    @Column(length = 2000)
	    private String message;

	    private Integer rating;

	    private String adminReply;

	    private LocalDateTime createdAt;

	    private LocalDateTime updatedAt;
}
