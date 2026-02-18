package com.example.quickstartt.product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository repo; // DB ile konuşacak olan kapı

    public ProductController(ProductRepository repo){
        this.repo = repo;
    }


    @GetMapping
    public List<Product> getAllProducts(){
        return repo.findAll(); // DB'deki products tablosundaki tüm verileri getirir
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable long id){ //PathVariable ile url deki {id} kısmını alır
        return repo.findById(id) // sadece id ye göre getirir
        .map(ResponseEntity::ok) // ürün ve kod dönerler( 200-404)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id, // url'deki id yi aldı
            @RequestBody Product updateProduct) {
        return repo.findById(id).map(p -> { // veritabanında bu id var mı , varsa içeri g,r
            p.setName(updateProduct.getName()); // güncelle
            p.setPrice(updateProduct.getPrice());
            Product saved = repo.save(p); // id varsa update yoksa insert
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build()); // id yoksa
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable long id){
            if (!repo.existsById(id)){ // var mı yok mu
                return ResponseEntity.notFound().build();
            }
            repo.deleteById(id);// varsa sil
            return ResponseEntity.noContent().build(); // başarılı silme için
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product){ //Postamanda yolldaığımız JSON u alır  ve Product nesnesine çevirir
        product.setId(null); // ID yi database üretecek bu nedenle gömnderilse bile yok sayıyoruz
        return repo.save(product); //DB' e ekler
    }
}



