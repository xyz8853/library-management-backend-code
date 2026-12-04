package library.com.pk.entity;

import java.time.LocalDateTime;

public class Notification {
	 private Long notificationId;

	    private String title;

//	    @Column(length = 2000)
	    private String message;

	    private Boolean isRead;

	    private LocalDateTime sentDate;

	    private LocalDateTime readDate;

	    private String priority;

	    private LocalDateTime createdAt;

	    private LocalDateTime updatedAt;
}
