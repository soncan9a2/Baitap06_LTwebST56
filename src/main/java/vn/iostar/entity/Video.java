package vn.iostar.entity;

import java.io.Serializable;
import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="videos")
@NamedQuery(name="Video.findAll", query="SELECT v FROM Video v")
@NamedQuery(name="Video.findByTitle", query="SELECT v FROM Video v WHERE v.title LIKE :title")
@NamedQuery(name="Video.findByCategory", query="SELECT v FROM Video v WHERE v.category.cateId = :categoryId")
@NamedQuery(name="Video.findByUser", query="SELECT v FROM Video v WHERE v.user.userId = :userId")
public class Video implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="video_id")
	private int videoId;

	@NotNull(message="Không được bỏ trống tiêu đề")
	@Column(name="title", columnDefinition = "nvarchar(200)")
	private String title;

	@Column(name="description", columnDefinition = "nvarchar(MAX)")
	private String description;

	@Column(name="poster", columnDefinition = "nvarchar(MAX)")
	private String poster;

	@Column(name="video_url", columnDefinition = "nvarchar(MAX)")
	private String videoUrl;

	@Column(name="views")
	private int views = 0;

	@Column(name="active")
	private boolean active = true;

	@Column(name="created_date")
	private Date createdDate;

	// ManyToOne with Category
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="category_id")
	private Category category;

	// ManyToOne with User
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="user_id")
	private User user;

	public Video() {
		super();
	}

	public Video(String title, String description, String poster, String videoUrl, Category category, User user) {
		super();
		this.title = title;
		this.description = description;
		this.poster = poster;
		this.videoUrl = videoUrl;
		this.category = category;
		this.user = user;
		this.createdDate = new Date(System.currentTimeMillis());
	}

	public int getVideoId() {
		return videoId;
	}

	public void setVideoId(int videoId) {
		this.videoId = videoId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPoster() {
		return poster;
	}

	public void setPoster(String poster) {
		this.poster = poster;
	}

	public String getVideoUrl() {
		return videoUrl;
	}

	public void setVideoUrl(String videoUrl) {
		this.videoUrl = videoUrl;
	}

	public int getViews() {
		return views;
	}

	public void setViews(int views) {
		this.views = views;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "Video [videoId=" + videoId + ", title=" + title + ", description=" + description + ", views=" + views
				+ ", active=" + active + ", createdDate=" + createdDate + "]";
	}
}
