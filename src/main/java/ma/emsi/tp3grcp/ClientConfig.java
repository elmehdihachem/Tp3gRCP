package ma.emsi.tp3grcp;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import stub.AuthenticationGrpc.*;

import static stub.AuthenticationGrpc.newBlockingStub;

@Configuration
public class ClientConfig {
    @Bean
    public ManagedChannel grpcChannel() {
        return ManagedChannelBuilder
                .forAddress("localhost", 9091) // Adresse et port du serveur gRPC
                .usePlaintext()
                .build();

    }
    @Bean
    public AuthenticationBlockingStub userServiceStub(ManagedChannel channel) {
        return newBlockingStub(channel);
    }
}
