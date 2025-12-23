package com.tcs.mappingjpa.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;



@Entity
@Data
@Table(name = "posts")
public class Post implements Serializable{	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String title;
	private String description;
	private String content;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date postedAt= new Date();
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date lastUpdatedAt = new Date();
	
	@ManyToMany(fetch=FetchType.EAGER, cascade= {CascadeType.PERSIST, CascadeType.MERGE})
//	@JoinTable(
//			name ="post_tags",
//			joinColumns = { @JoinColumn(name="post_id", referencedColumnName = "id")},
//			inverseJoinColumns = {@JoinColumn(name="tag_id", referencedColumnName="id")}
//			)
//	@ToString.Exclude
//	@EqualsAndHashCode.Exclude
	@JsonIgnore
	private Set<Tags> tags = new HashSet<>();
	
	public Post(String title, String description, String content) {
		this.title = title;
		this.description = description;
		this.content = content;
	}
	
	public Post() {}
}
