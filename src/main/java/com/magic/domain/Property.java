package com.magic.domain;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Property")
public class Property {

	public enum Status { PENDING, APPROVED, REJECTED }
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Long id;
	private String prop_role;
	private String prop_type;
//	private String resi_type;
	private String resiType;
	private String commType;
	private String loc_city;
	private String loc_locality;
	private String sub_locality;
	private String house_no;
	private String app_name; 
	private String project_name;
	private String flat_type; 
	private String no_bed;
	private String no_bath;
	private String no_balc;
	private String carp_area;
	private String o_room;
	private String furnishing;
	private String parking;
	private String floor;
	private String p_floor;
	private String p_status;   
	 private String role;
	private String p_age;     
	private String possession; 
	
	@Lob
	@Column(columnDefinition = "LONGTEXT")
	private String image;   
	
	@Lob
	@Column(columnDefinition = "LONGTEXT")
	private String video;
	
	private String ownership;
	private Long price;
	private Long price_sq;
	private String broker;
	private String b_price;
    @Lob
    @Column(columnDefinition = "TEXT")
	private String description;
    @Lob
    @Column(columnDefinition = "TEXT")
	private String amenities;
	// for Rera
	private String rera_Reg;
	private String rera_RegNo;
	private String rera_State;
	private String rera_LiceType;
	private String rera_ComName;

	@Lob
    @Column(columnDefinition = "TEXT")
	private String rera_ComAddr;
	private String rera_City;

    @Lob
	@Column(columnDefinition = "TEXT")
	private String rera_Description;
    private String rera_Mnum;
    private String rera_MnumOp;
    
    
    //office form entity//

    @Column(length = 50)   
	private String Located_in;
	
	@Column(length = 50)   
	private String Zone_type;

	@Lob
	@Column(columnDefinition = "TEXT")
    private String Built_area;

    @Column(length = 20)   
	private String Seating_cap;

	@Column(length = 20)   
	private String No_cabins;

	@Column(length = 20)   
	private String No_confroom;

	@Column(length = 20)   
	private String Reception_area;

	@Column(length = 20)   
	private String Pantry;

	@Column(length = 20)   
	private String Washroom;

    private Boolean Central_air;
    private Boolean Oxygen_duct;
    private Boolean Ups;


     //shop from entity//

    @Column(length = 20)   
	private String Enter_width;

	@Column(length = 20)   
	private String Cell_height;

	@Column(length = 100)  
	private String Loc_near;

	@Column(length = 30)   
	private String Park_type;

	@Column(length = 50)   
	private String Business_type;

	private String shop_facade;
    
    
      // warehouse from entity//

      @Column(length = 20)   
	  private String No_washroom;
    
       // Land from entity//

	   @Lob
	   @Column(columnDefinition = "TEXT")
       private String Plot_area;

       @Column(length = 20)   
	   private String prop_length;

	   @Column(length = 20)   
	   private String prop_breadth;

	   @Column(length = 30)   
	   private String Face_road;

	   @Column(length = 20)   
	   private String open_side;

       private Boolean Cons_status;
       @Column(length = 50)   
	   private String Contruction_type;

	   @Column(length = 30)   
	   private String Property_face;

	   @Lob
	   @Column(columnDefinition = "TEXT")
       private String Property_auth;

       @Column(length = 50)   
	   private String Industry_type;

       @Column(length = 30)   
	   private String Leased_type;

       @Column(length = 30)   
	   private String Curr_rent;

       @Column(length = 10)   
	   private String Lease_year; 
       
       @Column(name="sale_status")
       private String saleStatus = "AVAILABLE";

   // @ManyToOne(fetch = FetchType.LAZY)
    //@JoinColumn(name = "user_id")
    //private User user;

   
	@ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;
    
    
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
	//
	@Enumerated(EnumType.STRING)
    private Status approvalStatus = Status.PENDING;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getProp_role() {
		return prop_role;
	}
	public void setProp_role(String prop_role) {
		this.prop_role = prop_role;
	}
	public String getProp_type() {
		return prop_type;
	}
	public void setProp_type(String prop_type) {
		this.prop_type = prop_type;
	}
//	public String getResi_type() {
//		return resi_type;
//	}
//	public void setResi_type(String resi_type) {
//		this.resi_type = resi_type;
//	}
	
	 @Column(name = "Residential_type")  
    public String getResiType() {
        return resiType;
    }

    public void setResiType(String resiType) {
        this.resiType = resiType;
    }
	
	public String getCommType() {
		return commType;
	}
	public void setCommType(String commType) {
		this.commType = commType;
	}
	public String getLoc_city() {
		return loc_city;
	}
	public void setLoc_city(String loc_city) {
		this.loc_city = loc_city;
	}
	public String getLoc_locality() {
		return loc_locality;
	}
	public void setLoc_locality(String loc_locality) {
		this.loc_locality = loc_locality;
	}
	public String getSub_locality() {
		return sub_locality;
	}
	public void setSub_locality(String sub_locality) {
		this.sub_locality = sub_locality;
	}
	public String getHouse_no() {
		return house_no;
	}
	public void setHouse_no(String house_no) {
		this.house_no = house_no;
	}
	public String getApp_name() {
		return app_name;
	}
	public void setApp_name(String app_name) {
		this.app_name = app_name;
	}

	public String getProject_name() {
		return project_name;
	}

	public void setProject_name(String project_name) {
		this.project_name = project_name;
	}

	public String getFlat_type() {
		return flat_type;
	}
	public void setFlat_type(String flat_type) {
		this.flat_type = flat_type;
	}
	public String getNo_bed() {
		return no_bed;
	}
	public void setNo_bed(String no_bed) {
		this.no_bed = no_bed;
	}
	public String getNo_bath() {
		return no_bath;
	}
	public void setNo_bath(String no_bath) {
		this.no_bath = no_bath;
	}
	public String getNo_balc() {
		return no_balc;
	}
	public void setNo_balc(String no_balc) {
		this.no_balc = no_balc;
	}
	public String getCarp_area() {
		return carp_area;
	}
	public void setCarp_area(String carp_area) {
		this.carp_area = carp_area;
	}
	public String getO_room() {
		return o_room;
	}
	public void setO_room(String o_room) {
		this.o_room = o_room;
	}
	public String getFurnishing() {
		return furnishing;
	}
	public void setFurnishing(String furnishing) {
		this.furnishing = furnishing;
	}
	public String getParking() {
		return parking;
	}
	public void setParking(String parking) {
		this.parking = parking;
	}
	public String getFloor() {
		return floor;
	}
	public void setFloor(String floor) {
		this.floor = floor;
	}
	public String getP_floor() {
		return p_floor;
	}
	public void setP_floor(String p_floor) {
		this.p_floor = p_floor;
	}
	public String getP_status() {
		return p_status;
	}
	public void setP_status(String p_status) {
		this.p_status = p_status;
	}
	public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
	public String getP_age() {
		return p_age;
	}
	public void setP_age(String p_age) {
		this.p_age = p_age;
	}
	public String getPossession() {
		return possession;
	}
	public void setPossession(String possession) {
		this.possession = possession;
	}
	public String getImage() {
	    return image;
	}

	public void setImage(String image) {
	    this.image = image;
	}

	public String getVideo() {
	    return video;
	}

	public void setVideo(String video) {
	    this.video = video;
	}

	public String getOwnership() {
		return ownership;
	}
	public void setOwnership(String ownership) {
		this.ownership = ownership;
	}
	public Long getPrice() {
		return price;
	}
	public void setPrice(Long price) {
		this.price = price;
	}
	public Long getPrice_sq() {
		return price_sq;
	}
	public void setPrice_sq(Long price_sq) {
		this.price_sq = price_sq;
	}
	public String  getBroker() {
		return broker;
	}
	public void setBroker(String  broker) {
		this.broker = broker;
	}
	public String getB_price() {
		return b_price;
	}
	public void setB_price(String b_price) {
		this.b_price = b_price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getAmenities() {
		return amenities;
	}
	public void setAmenities(String amenities) {
		this.amenities = amenities;
	}
	//Rera
	public String getRera_Reg() {
		return rera_Reg;
	}
	public void setRera_Reg(String rera_Reg) {
		this.rera_Reg = rera_Reg;
	}
	public String getRera_RegNo() {
		return rera_RegNo;
	}
	public void setRera_RegNo(String rera_RegNo) {
		this.rera_RegNo = rera_RegNo;
	}
	public String getRera_State() {
		return rera_State;
	}
	public void setRera_State(String rera_State) {
		this.rera_State = rera_State;
	}
	public String getRera_LiceType() {
		return rera_LiceType;
	}
	public void setRera_LiceType(String rera_LiceType) {
		this.rera_LiceType = rera_LiceType;
	}
	public String getRera_ComName() {
		return rera_ComName;
	}
	public void setRera_ComName(String rera_ComName) {
		this.rera_ComName = rera_ComName;
	}
	public String getRera_ComAddr() {
		return rera_ComAddr;
	}
	public void setRera_ComAddr(String rera_ComAddr) {
		this.rera_ComAddr = rera_ComAddr;
	}
	public String getRera_City() {
		return rera_City;
	}
	public void setRera_City(String rera_City) {
		this.rera_City = rera_City;
	}
	public String getRera_Description() {
		return rera_Description;
	}
	public void setRera_Description(String rera_Description) {
		this.rera_Description = rera_Description;
	}
	public String getRera_Mnum() {
		return rera_Mnum;
	}
	public void setRera_Mnum(String rera_Mnum) {
		this.rera_Mnum = rera_Mnum;
	}
	public String getRera_MnumOp() {
		return rera_MnumOp;
	}
	public void setRera_MnumOp(String rera_MnumOp) {
		this.rera_MnumOp = rera_MnumOp;
	}
	
	public Status getApprovalStatus() {
        return approvalStatus;
    }

 // Office Form Entity
	public String getLocated_in() {
		return Located_in;
	}
	public void setLocated_in(String located_in) {
		Located_in = located_in;
	}

	public String getZone_type() {
		return Zone_type;
	}
	public void setZone_type(String zone_type) {
		Zone_type = zone_type;
	}

	public String getBuilt_area() {
		return Built_area;
	}
	public void setBuilt_area(String built_area) {
		Built_area = built_area;
	}

	public String getSeating_cap() {
		return Seating_cap;
	}
	public void setSeating_cap(String seating_cap) {
		Seating_cap = seating_cap;
	}

	public String getNo_cabins() {
		return No_cabins;
	}
	public void setNo_cabins(String no_cabins) {
		No_cabins = no_cabins;
	}

	public String getNo_confroom() {
		return No_confroom;
	}
	public void setNo_confroom(String no_confroom) {
		No_confroom = no_confroom;
	}

	public String getReception_area() {
		return Reception_area;
	}
	public void setReception_area(String reception_area) {
		Reception_area = reception_area;
	}

	public String getPantry() {
		return Pantry;
	}
	public void setPantry(String pantry) {
		Pantry = pantry;
	}

	public String getWashroom() {
		return Washroom;
	}
	public void setWashroom(String washroom) {
		Washroom = washroom;
	}

	public Boolean getCentral_air() {
		return Central_air;
	}
	public void setCentral_air(Boolean central_air) {
		Central_air = central_air;
	}

	public Boolean getOxygen_duct() {
		return Oxygen_duct;
	}
	public void setOxygen_duct(Boolean oxygen_duct) {
		Oxygen_duct = oxygen_duct;
	}

	public Boolean getUps() {
		return Ups;
	}
	public void setUps(Boolean ups) {
		Ups = ups;
	}

	// Shop Form Entity
	public String getEnter_width() {
		return Enter_width;
	}
	public void setEnter_width(String enter_width) {
		Enter_width = enter_width;
	}

	public String getCell_height() {
		return Cell_height;
	}
	public void setCell_height(String cell_height) {
		Cell_height = cell_height;
	}

	public String getLoc_near() {
		return Loc_near;
	}
	public void setLoc_near(String loc_near) {
		Loc_near = loc_near;
	}

	public String getPark_type() {
		return Park_type;
	}
	public void setPark_type(String park_type) {
		Park_type = park_type;
	}

	public String getBusiness_type() {
		return Business_type;
	}
	public void setBusiness_type(String business_type) {
		Business_type = business_type;
	}

	// Warehouse Form Entity
	public String getNo_washroom() {
		return No_washroom;
	}
	public void setNo_washroom(String no_washroom) {
		No_washroom = no_washroom;
	}

	// Land Form Entity
	public String getPlot_area() {
		return Plot_area;
	}
	public void setPlot_area(String plot_area) {
		Plot_area = plot_area;
	}

	public String getProp_length() {
		return prop_length;
	}
	public void setProp_length(String prop_length) {
		this.prop_length = prop_length;
	}

	public String getProp_breadth() {
		return prop_breadth;
	}
	public void setProp_breadth(String prop_breadth) {
		this.prop_breadth = prop_breadth;
	}

	public String getFace_road() {
		return Face_road;
	}
	public void setFace_road(String face_road) {
		Face_road = face_road;
	}

	public String getOpen_side() {
		return open_side;
	}
	public void setOpen_side(String open_side) {
		this.open_side = open_side;
	}

	public Boolean getCons_status() {
		return Cons_status;
	}
	public void setCons_status(Boolean cons_status) {
		Cons_status = cons_status;
	}

	public String getContruction_type() {
		return Contruction_type;
	}
	public void setContruction_type(String contruction_type) {
		Contruction_type = contruction_type;
	}

	public String getProperty_face() {
		return Property_face;
	}
	public void setProperty_face(String property_face) {
		Property_face = property_face;
	}

	public String getProperty_auth() {
		return Property_auth;
	}
	public void setProperty_auth(String property_auth) {
		Property_auth = property_auth;
	}

	public String getIndustry_type() {
		return Industry_type;
	}
	public void setIndustry_type(String industry_type) {
		Industry_type = industry_type;
	}

	public String getLeased_type() {
		return Leased_type;
	}
	public void setLeased_type(String leased_type) {
		Leased_type = leased_type;
	}

	public String getCurr_rent() {
		return Curr_rent;
	}
	public void setCurr_rent(String curr_rent) {
		Curr_rent = curr_rent;
	}

	public String getLease_year() {
		return Lease_year;
	}
	public void setLease_year(String lease_year) {
		Lease_year = lease_year;
	}

	public String getShop_facade() { 
        return shop_facade;
    }

    public void setShop_facade(String shop_facade) {
        this.shop_facade = shop_facade;
    }



	
	//
	// Setter
    public void setApprovalStatus(Status approvalStatus) {
        this.approvalStatus = approvalStatus;
    }
	
	
	@Override
	public String toString() {
		return "Agent [id=" + id + ", prop_role=" + prop_role + ", prop_type=" + prop_type + ", resiType=" + resiType
				+ ", commType=" + commType + ", loc_city=" + loc_city + ", loc_locality=" + loc_locality
				+ ", sub_locality=" + sub_locality + ", house_no=" + house_no + ", app_name=" + app_name + ", project_name=" + project_name
				+ ", flat_type=" + flat_type + ", no_bed=" + no_bed + ", no_bath=" + no_bath + ", no_balc=" + no_balc
				+ ", carp_area=" + carp_area + ", o_room=" + o_room + ", furnishing=" + furnishing + ", parking="
				+ parking + ", floor=" + floor + ", p_floor=" + p_floor + ", p_status=" + p_status + ", p_age=" + p_age
				+ ", possession=" + possession +  ", image=" + image + ", video=" + video
				+ ", ownership=" + ownership + ", price=" + price + ", price_sq=" + price_sq
				+ ", broker=" + broker + ", b_price=" + b_price + ", description=" + description + ", amenities="
				+ amenities + ", rera_RegNo=" + rera_RegNo + ", rera_State=" + rera_State + ", rera_LiceType="
				+ rera_LiceType + ", rera_ComName=" + rera_ComName + ", rera_ComAddr=" + rera_ComAddr + ", rera_City="
				+ rera_City + ", rera_Description=" + rera_Description + ", rera_Mnum=" + rera_Mnum + ", rera_MnumOp="
				+ rera_MnumOp + ", rera_Reg=" + rera_Reg + ", Located_in=" + Located_in
				+ ", Zone_type=" + Zone_type
				+ ", Built_area=" + Built_area
				+ ", Seating_cap=" + Seating_cap
				+ ", No_cabins=" + No_cabins
				+ ", No_confroom=" + No_confroom
				+ ", Reception_area=" + Reception_area
				+ ", Pantry=" + Pantry
				+ ", Washroom=" + Washroom
				+ ", Central_air=" + Central_air
				+ ", Oxygen_duct=" + Oxygen_duct
				+ ", Ups=" + Ups
				+ ", Enter_width=" + Enter_width
				+ ", Cell_height=" + Cell_height
				+ ", Loc_near=" + Loc_near
				+ ", Park_type=" + Park_type
				+ ", Business_type=" + Business_type
				+ ", No_washroom=" + No_washroom
				+ ", Plot_area=" + Plot_area
				+ ", prop_length=" + prop_length
				+ ", prop_breadth=" + prop_breadth
				+ ", Face_road=" + Face_road
				+ ", open_side=" + open_side
				+ ", Cons_status=" + Cons_status
				+ ", Contruction_type=" + Contruction_type
				+ ", Property_face=" + Property_face
				+ ", Property_auth=" + Property_auth
				+ ", Industry_type=" + Industry_type
				+ ", Leased_type=" + Leased_type
				+ ", Curr_rent=" + Curr_rent
				+ ", Lease_year=" + Lease_year
				+ ", shop_facade=" + shop_facade
				+ ", role=" + role
				+ "]";
	}
	public Property(Long id, String prop_role, String prop_type, String resiType, String commType, String loc_city,
			String loc_locality, String sub_locality, String house_no, String app_name, String project_name, String flat_type, String no_bed,
			String no_bath, String no_balc, String carp_area, String o_room, String furnishing, String parking,
			String floor, String p_floor, String p_status, String role, String p_age, String possession, String image, String video,
			String ownership, Long price, Long price_sq, String broker, String b_price, String description,
			String amenities, String rera_RegNo, String rera_State, String rera_LiceType, String rera_ComName,
			String rera_ComAddr, String rera_City, String rera_Description, String rera_Mnum, String rera_MnumOp,
			String rera_Reg,  String Located_in,
			String Zone_type,
			String Built_area,
			String Seating_cap,
			String No_cabins,
			String No_confroom,
			String Reception_area,
			String Pantry,
			String Washroom,
			Boolean Central_air,
			Boolean Oxygen_duct,
			Boolean Ups,
			String Enter_width,
			String Cell_height,
			String Loc_near,
			String Park_type,
			String Business_type,
			String No_washroom,
			String Plot_area,
			String prop_length,
			String prop_breadth,
			String Face_road,
			String open_side,
			Boolean Cons_status,
			String Contruction_type,
			String Property_face,
			String Property_auth,
			String Industry_type,
			String Leased_type,
			String Curr_rent,
			String Lease_year,
			String shop_facade) {
		super();
		this.id = id;
		this.prop_role = prop_role;
		this.prop_type = prop_type;
		this.resiType = resiType;
		this.commType = commType;
		this.loc_city = loc_city;
		this.loc_locality = loc_locality;
		this.sub_locality = sub_locality;
		this.house_no = house_no;
		this.app_name = app_name;
		this.project_name = project_name;
		this.flat_type = flat_type;
		this.no_bed = no_bed;
		this.no_bath = no_bath;
		this.no_balc = no_balc;
		this.carp_area = carp_area;
		this.o_room = o_room;
		this.furnishing = furnishing;
		this.parking = parking;
		this.floor = floor;
		this.p_floor = p_floor;
		this.p_status = p_status;
		this.role = role;
		this.p_age = p_age;
		this.possession = possession;
		this.image = image;
		this.video = video;
		this.ownership = ownership;
		this.price = price;
		this.price_sq = price_sq;
		this.broker = broker;
		this.b_price = b_price;
		this.description = description;
		this.amenities = amenities;
		this.rera_RegNo = rera_RegNo;
		this.rera_State = rera_State;
		this.rera_LiceType = rera_LiceType;
		this.rera_ComName = rera_ComName;
		this.rera_ComAddr = rera_ComAddr;
		this.rera_City = rera_City;
		this.rera_Description = rera_Description;
		this.rera_Mnum = rera_Mnum;
		this.rera_MnumOp = rera_MnumOp;
		this.rera_Reg = rera_Reg;
		this.Located_in = Located_in;
		this.Zone_type = Zone_type;
		this.Built_area = Built_area;
		this.Seating_cap = Seating_cap;
		this.No_cabins = No_cabins;
		this.No_confroom = No_confroom;
		this.Reception_area = Reception_area;
		this.Pantry = Pantry;
		this.Washroom = Washroom;
		this.Central_air = Central_air;
		this.Oxygen_duct = Oxygen_duct;
		this.Ups = Ups;
		this.Enter_width = Enter_width;
		this.Cell_height = Cell_height;
		this.Loc_near = Loc_near;
		this.Park_type = Park_type;
		this.Business_type = Business_type;
		this.No_washroom = No_washroom;
		this.Plot_area = Plot_area;
		this.prop_length = prop_length;
		this.prop_breadth = prop_breadth;
		this.Face_road = Face_road;
		this.open_side = open_side;
		this.Cons_status = Cons_status;
		this.Contruction_type = Contruction_type;
		this.Property_face = Property_face;
		this.Property_auth = Property_auth;
		this.Industry_type = Industry_type;
		this.Leased_type = Leased_type;
		this.Curr_rent = Curr_rent;
		this.Lease_year = Lease_year;
		this.shop_facade = shop_facade;
		}
	public Property() {
		super();
	}
	
	
	//
	@Lob
	@Column(name = "reject_reason")
    private String rejectReason;

	public String getRejectReason() {
		return rejectReason;
	}

	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
	}

	
	@CreationTimestamp
    private LocalDateTime createdAt;


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}	
}