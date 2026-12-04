package library.com.pk.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Fine {

	   private Long fineId;

	    private Double amount;

	    private String fineReason;

	    private LocalDate fineDate;

	    private LocalDate dueDate;

	    private String paymentStatus;

	    private String paymentMethod;

	    private LocalDate paidDate;

	    private String remarks;

	    private LocalDateTime createdAt;
}
