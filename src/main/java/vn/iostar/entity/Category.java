package vn.iostar.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="categories")
@NamedQuery(name="Category.findAll", query="SELECT c FROM Category c")
@NamedQuery(name="Category.findByName", query="SELECT c FROM Category c WHERE c.cateName LIKE :catename")
public class Category implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="cate_id")
	private int cateId;

	@NotNull(message="Không được bỏ trống")
	@Column(name="cate_name", columnDefinition = "nvarchar(200)")
	private String cateName;

	@Column(name="icons", columnDefinition = "nvarchar(MAX)")
	private String icons;

	@Column(name="status")
	private boolean status = true;

	// OneToMany with Video
	@OneToMany(mappedBy="category", fetch=FetchType.LAZY)
	private List<Video> videos;

	public Category() {
		super();
	}

	public Category(String cateName, String icons, boolean status) {
		super();
		this.cateName = cateName;
		this.icons = icons;
		this.status = status;
	}

	public Category(int cateId, String cateName, String icons, boolean status) {
		super();
		this.cateId = cateId;
		this.cateName = cateName;
		this.icons = icons;
		this.status = status;
	}

	public int getCateId() {
		return cateId;
	}

	public void setCateId(int cateId) {
		this.cateId = cateId;
	}

	public String getCateName() {
		return cateName;
	}

	public void setCateName(String cateName) {
		this.cateName = cateName;
	}

	public String getIcons() {
		return icons;
	}

	public void setIcons(String icons) {
		this.icons = icons;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public List<Video> getVideos() {
		return videos;
	}

	public void setVideos(List<Video> videos) {
		this.videos = videos;
	}

	@Override
	public String toString() {
		return "Category [cateId=" + cateId + ", cateName=" + cateName + ", icons=" + icons + ", status=" + status + "]";
	}
}
