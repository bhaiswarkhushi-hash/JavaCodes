package com.thisKeyword;

public class Movie {

	 int movieId;
	    String movieName;
	    String director;
	    String language;
	    double rating;

	    Movie(int movieId, String movieName, String director, String language, double rating)
	    {
	        this.movieId = movieId;
	        this.movieName = movieName;
	        this.director = director;
	        this.language = language;
	        this.rating = rating;
	    }

	    void display()
	    {
	        System.out.println("Movie ID: " + movieId);
	        System.out.println("Movie Name: " + movieName);
	        System.out.println("Director: " + director);
	        System.out.println("Language: " + language);
	        System.out.println("Rating: " + rating);
	    }
}
