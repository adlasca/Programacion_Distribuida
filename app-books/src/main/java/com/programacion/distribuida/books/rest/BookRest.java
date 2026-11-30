package com.programacion.distribuida.books.rest;

import com.programacion.distribuida.books.db.Book;
import com.programacion.distribuida.books.dtos.BookDto;
import com.programacion.distribuida.books.repo.BookRepository;
import com.programacion.distribuida.books.services.interfaces.BookService;
import io.smallrye.stork.Stork;
import io.smallrye.stork.api.Service;
import io.smallrye.stork.api.ServiceInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.awt.*;
import java.util.List;
import java.util.Map;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookRest {

    final BookService bookService;

    @Inject
    public BookRest(BookService bookService){
        this.bookService = bookService;
    }

    @GET
    public List<BookDto> findAll(){
        return  bookService.findAll();
    }

    @GET
    @Path("/{isbn}")
    public Response getById(@PathParam("isbn") String isbn){
        return  bookService.findByIdOptional(isbn)
                .map(Response::ok)
                .orElse(Response.status(Response.Status.NOT_FOUND))
                .build();
    }

    @GET
    @Path("/test")
    public String test(){

        Stork stork = Stork.getInstance();

        //Contenido del registro de servicios
        Map<String, Service> services =stork.getServices();

        services.forEach((name, service) -> {
            System.out.println("-----------------------------------");
            System.out.println("Service name: "+name);

            service.getInstances()
                    .subscribe()
                    .with(list->{
                        for (var it:list){
                            System.out.println("Instance: "+it.getHost()+ ": "+it.getPort());
                        }
            });
        });

        Service service = stork.getService("app-authors");

        List<ServiceInstance>instancias = service.getInstances().await().indefinitely();

        ServiceInstance serviceInstance = service.getLoadBalancer()
                .selectServiceInstance(instancias);

        System.out.println("Selected instance: "+ serviceInstance.getHost()+": "+ serviceInstance.getPort());

        return  "test";
    }
}
