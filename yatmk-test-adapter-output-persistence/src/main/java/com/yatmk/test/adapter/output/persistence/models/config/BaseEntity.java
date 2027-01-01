package com.yatmk.test.adapter.output.persistence.models.config;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Version;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditUserListener.class)
public abstract class BaseEntity implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@CreationTimestamp
	@Column(name = "created_date", updatable = false, nullable = false)
	private LocalDateTime createdDate;

	@UpdateTimestamp
	@Column(name = "last_modified_date", nullable = false)
	private LocalDateTime lastModifiedDate;

	@Version
	@Column(name = "version", nullable = false)
	private Long version;

	@CreatedBy
	@Column(name = "created_by_user", updatable = false, nullable = false)
	private String createdBy;

	@LastModifiedBy
	@Column(name = "last_modified_by_user", nullable = false)
	private String lastModifiedBy;

}
