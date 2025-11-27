package com.foundjava.exercises8;

import java.util.Objects;

public class Location {
	
	    private String address;
	    private int capacity;
	    private double pricePerDay;
	    public final String getAddress()
	    {
	    return address;
	    }
	    public final void setAddress(String address)
	    {
	    this.address = address;
	    }
	    public final int getCapacity()
	    {
	    return capacity;
	    }
	    public final void setCapacity(int capacity)
	    {
	    this.capacity = capacity;
	    }
	    public final double getPricePerDay()
	    {
	    return pricePerDay;
	    }
	    public final void setPricePerDay(double pricePerDay)
	    {
	    this.pricePerDay = pricePerDay;
	    }
	    public String toString()
	    {
	        return this.getClass().getSimpleName() + " " + 
	        getAddress() + " holds " + getCapacity() + " and costs " +
	        getPricePerDay() + " per day";
	    }
	    
	    @Override
		public int hashCode() {
			return Objects.hash(address, capacity, pricePerDay);
		}
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Location other = (Location) obj;
			return Objects.equals(address, other.address) && capacity == other.capacity
					&& Double.doubleToLongBits(pricePerDay) == Double.doubleToLongBits(other.pricePerDay);
		}
	}