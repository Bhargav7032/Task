package com.ciq.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



@Entity
public class TvShows {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.AUTO)
	    private int id;
	    private String title;
	    private String date;
	    private float rateing;
		public TvShows() {
			super();
			// TODO Auto-generated constructor stub
		}
		public TvShows(int id, String title, String date, float rateing) {
			super();
			this.id = id;
			this.title = title;
			this.date = date;
			this.rateing = rateing;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getDate() {
			return date;
		}
		public void setDate(String date) {
			this.date = date;
		}
		public float getRateing() {
			return rateing;
		}
		public void setRateing(float rateing) {
			this.rateing = rateing;
		}
		@Override
		public String toString() {
			return "TvShows [id=" + id + ", title=" + title + ", date=" + date + ", rateing=" + rateing + "]";
		}
	    
	}


