package library.com.pk.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Reservation {

	 private Long reservationId;

	    private LocalDate reservationDate;

	    private LocalDate expiryDate;

	    private Integer queuePosition;

	    private Boolean notificationSent;

	    private String remarks;

	    private LocalDateTime createdAt;

	    private LocalDateTime updatedAt;
}
