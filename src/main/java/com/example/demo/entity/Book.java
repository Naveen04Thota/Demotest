package com.example.demo.entity;

import jakarta.persistence.*;
@Entity
@Table(name="book")
public class Book {
            @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;
        private String title;
        private String authorName;
        private double rating;
        private int noOfPages;

        // Constructors
        public Book() {}

        public Book(String name, String title, String authorName, double rating, int noOfPages) {
            this.name = name;
            this.title = title;
            this.authorName = authorName;
            this.rating = rating;
            this.noOfPages = noOfPages;
        }

        // Getters & Setters
        public Long getId() { return id; }

        public void setId(Long id) { this.id = id; }

        public String getName() { return name; }

        public void setName(String name) { this.name = name; }

        public String getTitle() { return title; }

        public void setTitle(String title) { this.title = title; }

        public String getAuthorName() { return authorName; }

        public void setAuthorName(String authorName) { this.authorName = authorName; }

        public double getRating() { return rating; }

        public void setRating(double rating) { this.rating = rating; }

        public int getNoOfPages() { return noOfPages; }

        public void setNoOfPages(int noOfPages) { this.noOfPages = noOfPages; }

}
