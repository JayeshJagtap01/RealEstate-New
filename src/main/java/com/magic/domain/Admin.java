package com.magic.domain;

import java.time.LocalDate;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

 	
	@Entity
	@Table(name = "admin")
	public class Admin {
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		
		private Long id;
		private String role;
		private String name;
		@Column(unique = true)
		private String email;
		private String password;
		private String mnum;
		private String designation;
		@Lob
		@Column(columnDefinition = "TEXT")
		private String address;
		private String permission;
		@Column(nullable = false)
	    private boolean active = true;
		@Lob
		@Column(columnDefinition = "LONGTEXT")
		private String image; 
		// Base64 string for one image
		
		

		@Override
		public String toString() {
			return "Admin [id=" + id + ", role=" + role + ", name=" + name + ", email=" + email + ", password="
					+ password + ", mnum=" + mnum + ", designation=" + designation + " , address=" + address + " , permission=" + permission + ", active=" + active + ", image=" + image + "]";
		}
	
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getRole() {
			return role;
		}
		public void setRole(String role) {
			this.role = role;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getMnum() {
			return mnum;
		}
		public void setMnum(String mnum) {
			this.mnum = mnum;
		}
		public String getDesignation() {
			return designation;
		}
		public void setDesignation(String designation) {
			this.designation = designation;
		}
		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public String getPermission() {
			return permission;
		}

		public void setPermission(String permission) {
			this.permission = permission;
		}
		public boolean isActive() { return active; }
		   public void setActive(boolean active) { this.active = active; }
		   
		   public String getImage() {
				return image;
			}
			public void setImage(String image) {
				this.image = image;
			}
	
		public Admin(Long id, String role, String name, String email, String password, String mnum, String designation, String address, String permission, boolean active, String image) {
			super();
			this.id = id;
			this.role = role;
			this.name = name;
			this.email = email;
			this.password = password;
			this.mnum = mnum;
			this.designation = designation;
			this.address = address;
			this.permission = permission;
			this.active = true;
			this.image = image;
			
		}
		
		
		public Admin() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
		// cms entity//
		
		 @Lob
		   @Column(columnDefinition = "LONGTEXT")
		 private String header_img;
		 
		 private String cms_caption;
		 
		 @Lob
		   @Column(columnDefinition = "LONGTEXT")
		  private String banner_image;
		 
		 private LocalDate headerStartDate;
		  private LocalDate headerEndDate;
		  
		  @Lob
		  @Column(columnDefinition = "LONGTEXT")
		  private String cardsText;
		  
		 
		  @Lob
		  @Column(columnDefinition = "LONGTEXT")
		  private String card1Image;

		  private String card1Title;

		  @Column(length = 500)
		  private String card1Desc;

		  @Lob
		  @Column(columnDefinition = "LONGTEXT")
		  private String card2Image;

		  private String card2Title;

		  @Column(length = 500)
		  private String card2Desc;

		 
		  @Lob
		  @Column(columnDefinition = "LONGTEXT")
		  private String industryJson;

		  @Lob
		  @Column(columnDefinition = "LONGTEXT")
		  private String legalJson; 
		  
		  
		  // setter and getter//
		  
	
		  public String getHeader_img() {
			return header_img;
		}

		 public String getIndustryJson() {
			return industryJson;
		}

		  public void setIndustryJson(String industryJson) {
			  this.industryJson = industryJson;
		  }

		  public String getLegalJson() {
			  return legalJson;
		  }

		  public void setLegalJson(String legalJson) {
			  this.legalJson = legalJson;
		  }

		 public String getCard1Image() {
			return card1Image;
		}

		  public void setCard1Image(String card1Image) {
			  this.card1Image = card1Image;
		  }

		  public String getCard1Title() {
			  return card1Title;
		  }

		  public void setCard1Title(String card1Title) {
			  this.card1Title = card1Title;
		  }

		  public String getCard1Desc() {
			  return card1Desc;
		  }

		  public void setCard1Desc(String card1Desc) {
			  this.card1Desc = card1Desc;
		  }

		  public String getCard2Image() {
			  return card2Image;
		  }

		  public void setCard2Image(String card2Image) {
			  this.card2Image = card2Image;
		  }

		  public String getCard2Title() {
			  return card2Title;
		  }

		  public void setCard2Title(String card2Title) {
			  this.card2Title = card2Title;
		  }

		  public String getCard2Desc() {
			  return card2Desc;
		  }

		  public void setCard2Desc(String card2Desc) {
			  this.card2Desc = card2Desc;
		  }

		 public String getCardsText() {
			return cardsText;
		}

		  public void setCardsText(String cardsText) {
			  this.cardsText = cardsText;
		  }

		 public void setHeader_img(String header_img) {
			 this.header_img = header_img;
		 }
	  
		   public String getCms_caption() { return cms_caption; }
		  
		  public void setCms_caption(String cms_caption) { this.cms_caption =
		  cms_caption; }
		  
		  public String getBanner_image() { return banner_image; }
		  
		  public void setBanner_image(String banner_image) { this.banner_image =
		  banner_image; }
		   
		  
		 
		public LocalDate getHeaderStartDate() {
			return headerStartDate;
		}

		  public void setHeaderStartDate(LocalDate headerStartDate) {
			  this.headerStartDate = headerStartDate;
		  }

		  public LocalDate getHeaderEndDate() {
			  return headerEndDate;
		  }

		  public void setHeaderEndDate(LocalDate headerEndDate) {
			  this.headerEndDate = headerEndDate;
		  }
		  
		  //
		
		  public String getCardValue(String key) {
			    if (this.cardsText == null || this.cardsText.isEmpty()) return "";
			    try {
			        ObjectMapper mapper = new ObjectMapper();
			        Map<String, String> map = mapper.readValue(this.cardsText, new TypeReference<Map<String, String>>() {});
			        return map.getOrDefault(key, "");
			    } catch (Exception e) {
			        e.printStackTrace();
			        return "";
			    }
			}

}
