package com.ciq.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



@Entity
public class Movies {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.AUTO)
	    private int mid;
	    private String title;
	    private String date;
	    private float rateing;

	    public Movies() {
	    	
	    }

	    public Movies(int mid, String title, String date, float rateing) {
	        this.mid = mid;
	        this.title = title;
	        this.date = date;
	        this.rateing = rateing;
	    }

		public int getMid() {
			return mid;
		}

		public void setMid(int mid) {
			this.mid = mid;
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
			return "Movies [mid=" + mid + ", title=" + title + ", date=" + date + ", rateing=" + rateing + "]";
		}

	}


