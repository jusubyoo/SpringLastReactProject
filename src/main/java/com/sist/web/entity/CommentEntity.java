package com.sist.web.entity;

import java.util.*;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
/*
 * 	NO      NOT NULL NUMBER         
	CNO              NUMBER         
	TYPE             NUMBER         
	ID               VARCHAR2(20)   
	NAME    NOT NULL VARCHAR2(51)   
	MSG     NOT NULL VARCHAR2(4000) 
	REGDATE          DATE     
 */
@Entity
@Table(name = "comment_2")
@Data
@DynamicInsert
@DynamicUpdate
public class CommentEntity {
	@Id
	private int no;
	
	@Column(updatable = false, insertable = true)
	private int cno; 
	
	@Column(updatable = false, insertable = true)
	private String id;
	
	@Column(updatable = false, insertable = true)
	private String name;
	private String msg;
	
	@Column(updatable = false, insertable = true)
	private Date regdate;
}
