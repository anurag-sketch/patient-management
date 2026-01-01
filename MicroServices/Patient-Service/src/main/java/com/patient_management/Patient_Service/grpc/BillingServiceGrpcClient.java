package com.patient_management.Patient_Service.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class BillingServiceGrpcClient {
    private static final Logger log = LoggerFactory.getLogger(BillingServiceGrpcClient.class);
    //The below code is used to create a gRPC client stub for the BillingService.
    private final BillingServiceGrpc.BillingServiceBlockingStub blockingStub;

    public BillingServiceGrpcClient(
            @Value("${billing-service.address:localhost}") String serverAddress,
            @Value("${billing-service.port:9001}") int serverPort
    ) {
        log.info("Initializing BillingServiceGrpcClient");
        ManagedChannel channel = ManagedChannelBuilder.forAddress(serverAddress, serverPort).usePlaintext().build();
        blockingStub = BillingServiceGrpc.newBlockingStub(channel);
    }

    public BillingResponse createBillingAccount(String patientId, String Name, String Email) {
   //  log("Creating billing account via gRPC for patientId: {}", patientId);
        BillingRequest request = BillingRequest.newBuilder()
                .setPatientId(patientId)
                .setName(Name)
                .setEmail(Email)
                .build();

        BillingResponse response = blockingStub.createBillingAccount(request);
      //  log("Received billing account response via gRPC: {}", response);

        return response;
    }
}
