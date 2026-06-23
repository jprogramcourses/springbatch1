package com.juan.spring.batch.springbatch1.config;

import com.juan.spring.batch.springbatch1.listeners.JobCompletionNotificationListener;
import com.juan.spring.batch.springbatch1.model.PersonDTO;
import com.juan.spring.batch.springbatch1.processors.PersonItemProcessor;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.FlatFileItemWriter;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.infrastructure.item.file.transform.PassThroughLineAggregator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import javax.sql.DataSource;

@Configuration
public class BatchConfig {

    @Bean
    public DataSourceTransactionManager transactionManager(DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean
    public Job readFilePersonJob(JobRepository jobRepository, Step step1, JobCompletionNotificationListener jobCompletionNotificationListener){
        return new JobBuilder(jobRepository)
                .listener(jobCompletionNotificationListener)
                .start(step1)
                .build();
    }

    @Bean
    public Step step1(JobRepository jobRepository, DataSourceTransactionManager transactionManager,
                      FlatFileItemReader<PersonDTO> reader, PersonItemProcessor processor, FlatFileItemWriter<PersonDTO> flatFileItemWriter){
        return new StepBuilder(jobRepository).<PersonDTO, PersonDTO>chunk(3)
                .transactionManager(transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(flatFileItemWriter)
                .build();
    }

    @Bean
    public FlatFileItemReader<PersonDTO> personReader(){
        return new FlatFileItemReaderBuilder<PersonDTO>()
                .name("personItemReader")
                .resource(new ClassPathResource("D:\\intellij\\ws_springbatch1\\springbatch1\\inputFiles\\inputPersonFile.csv"))
                .delimited()
                .names("name", "lastname")
                .targetType(PersonDTO.class)
                .build();
    }

    @Bean
    public PersonItemProcessor personProcessor(){
        return new PersonItemProcessor();
    }

    @Bean
    public FlatFileItemWriter<PersonDTO> personWriter(){
        return  new FlatFileItemWriterBuilder<PersonDTO>()
                .name("itemWriter")
                .resource(new FileSystemResource("D:\\intellij\\ws_springbatch1\\springbatch1\\inputFiles\\outputPersonFile.csv"))
                .lineAggregator(new PassThroughLineAggregator<>())
                .build();
    }

    @Bean
    public JdbcBatchItemWriter<PersonDTO> writer(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<PersonDTO>()
                .sql("INSERT INTO people (first_name, last_name) VALUES (:firstName, :lastName)")
                .dataSource(dataSource)
                .beanMapped()
                .build();
    }

}
