package me.iamkhs.springelasticsearch.controller;

import lombok.RequiredArgsConstructor;
import me.iamkhs.springelasticsearch.model.Product;
import me.iamkhs.springelasticsearch.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products/search")
@RequiredArgsConstructor
public class ProductSearchController {

    private final ProductService searchService;

    /*
     Full-text search endpoint
     Example: /search/fulltext?q=smartphone
     Searches the 'description' field for the exact words in the query (analyzed text)
    */
    @GetMapping("/fulltext")
    public List<Product> fullText(@RequestParam String q) {
        return searchService.fullTextSearch(q);
    }

    /*
     Fuzzy search endpoint
     Example: /search/fuzzy?q=Aple
     Searches the 'title' field allowing small typos in the query (AUTO fuzziness)
     */
    @GetMapping("/fuzzy")
    public List<Product> fuzzy(@RequestParam String q) {
        return searchService.fuzzySearch(q);
    }


    /*
    Prefix search endpoint
    Example: /search/prefix?q=Ap
    Finds products where 'title' starts with the given prefix (good for autocomplete)
     */
    @GetMapping("/prefix")
    public List<Product> prefix(@RequestParam String q) {
        return searchService.prefixSearch(q);
    }


    @GetMapping("/price")
    public List<Product> priceRange(@RequestParam double min, @RequestParam double max) {
        return searchService.rangeSearch(min, max);
    }

    @GetMapping("/all")
    public Iterable<Product> all()  {
        return searchService.getAll();
    }
}
