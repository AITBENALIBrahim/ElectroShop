package com.example.ElectroShop.batch;

import com.example.ElectroShop.model.Product;
import com.example.ElectroShop.repository.ProductRepository;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;

@Component
public class BatchConfig {
    @Bean
    public ItemReader<Product> productItemReader(){
        return new FlatFileItemReaderBuilder<Product>()
                .name("productReader")
                .resource(new ClassPathResource("suppliers_inventory.csv"))
                .delimited()
                .names("name", "category", "price", "stockQuantity")
                .fieldSetMapper(fieldSet -> {
                    Product product = new Product();
                    product.setName(fieldSet.readString("name"));
                    product.setCategory(fieldSet.readString("category"));
                    product.setPrice(fieldSet.readDouble("price"));
                    product.setStockQuantity(fieldSet.readInt("stockQuantity"));
                    return product;
                })
                .linesToSkip(1)
                .build();
    }

    @Bean
    public ItemProcessor<Product, Product> productItemProcessor(){
        return product -> {
            System.out.println("[Batch Processor] Processing and verifying the product coming from the supplier: " + product.getName());
            product.setPrice(product.getPrice() * 0.9);
            return product;
        };
    }

    @Bean
    public ItemWriter<Product> productItemWriter(ProductRepository productRepository){
        return products -> {
            System.out.println("[Batch Writer] === Inputting a batch of size " + products.size() + " Products for the database ===");
            productRepository.saveAll(products);
        };
    }

    @Bean
    public Step importProductsStep(JobRepository jobRepository,
                                   PlatformTransactionManager transactionManager,
                                   ProductRepository productRepository){
        return new StepBuilder("importProductsStep", jobRepository)
                .<Product, Product>chunk(2, transactionManager)
                .reader(productItemReader())
                .processor(productItemProcessor())
                .writer(productItemWriter(productRepository))
                .build();
    }

    @Bean
    public Job importProductsJob(JobRepository jobRepository, Step importProcuctsStep){
        return new JobBuilder("importProductsJob", jobRepository)
                .start(importProcuctsStep)
                .build();
    }
}
