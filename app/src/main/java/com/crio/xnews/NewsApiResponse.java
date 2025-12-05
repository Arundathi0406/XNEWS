package com.crio.xnews;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NewsApiResponse {

// TODO: CRIO_TASK_MODULE_PROJECT
// Use your IDE to generate getters and setters for the variables declared above.
// Use your IDE to generate the toString method to provide a string representation of the variables.
private int totalResults;
private List<NewsArticle> articles;

// Constructor
public NewsApiResponse(int totalResults, List<NewsArticle> articles) {
    this.totalResults = totalResults;
    this.articles = articles;
}

// Default Constructor
public NewsApiResponse() {
    this.articles = null;
}

// Getters and Setters
public int getTotalResults() {
    return totalResults;
}

public void setTotalResults(int totalResults) {
    this.totalResults = totalResults;
}

public List<NewsArticle> getArticles() {
    return articles;
}

public void setArticles(List<NewsArticle> articles) {
    this.articles = articles;
}

@Override
public String toString() {
    return "NewsApiResponse{" +
            "totalResults=" + totalResults +
            ", articles=" + articles +
            '}';
}

@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    NewsApiResponse that = (NewsApiResponse) o;
    return totalResults == that.totalResults && Objects.equals(articles, that.articles);
}

@Override
public int hashCode() {
    return Objects.hash(totalResults, articles);
}
}
