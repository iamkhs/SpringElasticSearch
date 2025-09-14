package me.iamkhs.springelasticsearch.service;

import co.elastic.clients.elasticsearch._types.query_dsl.*;
import lombok.RequiredArgsConstructor;
import me.iamkhs.springelasticsearch.model.Product;
import me.iamkhs.springelasticsearch.repository.ProductRepository;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;
    private final ElasticsearchOperations operations;

    // Full-text search on the 'description' field
    public List<Product> fullTextSearch(String keyword) {
        Query query = MatchQuery.of(m -> m
                .field("description") // field to search
                .query(keyword)       // search term
        )._toQuery();

        return search(query); // call generic search method
    }

    // Fuzzy search on the 'title' field (handles typos)
    public List<Product> fuzzySearch(String keyword) {
        Query query = MatchQuery.of(f -> f
                .field("title")     // field to search
                .query(keyword)     // search term
                .fuzziness("AUTO")  // allow minor typos automatically
        )._toQuery();

        return search(query);
    }

    // Prefix search on the 'title' field (for autocomplete / starts-with)
    public List<Product> prefixSearch(String prefix) {
        Query query = PrefixQuery.of(p -> p
                .field("title") // field to search
                .value(prefix)  // prefix term
        )._toQuery();

        return search(query);
    }

    // Range search on 'price' field
    public List<Product> rangeSearch(double minPrice, double maxPrice) {
        Query query = RangeQuery.of(rq -> rq
                .number(nrq -> nrq
                        .field("price")   // field to search
                        .gte(minPrice)    // minimum price
                        .lte(maxPrice)    // maximum price
                )
        )._toQuery();

        return search(query);
    }

    // Generic method to execute a query and return results
    private List<Product> search(Query query) {
        SearchHits<Product> hits = operations.search(getNativeQuery(query), Product.class);
        return hits.stream().map(SearchHit::getContent).toList(); // extract Product objects
    }

    // Helper to wrap Query into a NativeQuery
    private static NativeQuery getNativeQuery(Query query) {
        return NativeQuery.builder()
                .withQuery(query)
                .build();
    }

    // Save multiple products in bulk
    public void saveAll(List<Product> products) {
        repository.saveAll(products);
    }

    // Retrieve all products from Elasticsearch
    public Iterable<Product> getAll() {
        return this.repository.findAll();
    }
}
