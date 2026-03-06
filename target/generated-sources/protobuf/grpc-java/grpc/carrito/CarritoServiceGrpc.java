package grpc.carrito;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.0)",
    comments = "Source: carrito.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CarritoServiceGrpc {

  private CarritoServiceGrpc() {}

  public static final String SERVICE_NAME = "CarritoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<grpc.carrito.Empty,
      grpc.carrito.ListaProductos> getListarProductosMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListarProductos",
      requestType = grpc.carrito.Empty.class,
      responseType = grpc.carrito.ListaProductos.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<grpc.carrito.Empty,
      grpc.carrito.ListaProductos> getListarProductosMethod() {
    io.grpc.MethodDescriptor<grpc.carrito.Empty, grpc.carrito.ListaProductos> getListarProductosMethod;
    if ((getListarProductosMethod = CarritoServiceGrpc.getListarProductosMethod) == null) {
      synchronized (CarritoServiceGrpc.class) {
        if ((getListarProductosMethod = CarritoServiceGrpc.getListarProductosMethod) == null) {
          CarritoServiceGrpc.getListarProductosMethod = getListarProductosMethod =
              io.grpc.MethodDescriptor.<grpc.carrito.Empty, grpc.carrito.ListaProductos>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListarProductos"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  grpc.carrito.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  grpc.carrito.ListaProductos.getDefaultInstance()))
              .setSchemaDescriptor(new CarritoServiceMethodDescriptorSupplier("ListarProductos"))
              .build();
        }
      }
    }
    return getListarProductosMethod;
  }

  private static volatile io.grpc.MethodDescriptor<grpc.carrito.ProductoRequest,
      grpc.carrito.Respuesta> getAgregarProductoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AgregarProducto",
      requestType = grpc.carrito.ProductoRequest.class,
      responseType = grpc.carrito.Respuesta.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<grpc.carrito.ProductoRequest,
      grpc.carrito.Respuesta> getAgregarProductoMethod() {
    io.grpc.MethodDescriptor<grpc.carrito.ProductoRequest, grpc.carrito.Respuesta> getAgregarProductoMethod;
    if ((getAgregarProductoMethod = CarritoServiceGrpc.getAgregarProductoMethod) == null) {
      synchronized (CarritoServiceGrpc.class) {
        if ((getAgregarProductoMethod = CarritoServiceGrpc.getAgregarProductoMethod) == null) {
          CarritoServiceGrpc.getAgregarProductoMethod = getAgregarProductoMethod =
              io.grpc.MethodDescriptor.<grpc.carrito.ProductoRequest, grpc.carrito.Respuesta>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AgregarProducto"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  grpc.carrito.ProductoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  grpc.carrito.Respuesta.getDefaultInstance()))
              .setSchemaDescriptor(new CarritoServiceMethodDescriptorSupplier("AgregarProducto"))
              .build();
        }
      }
    }
    return getAgregarProductoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<grpc.carrito.Empty,
      grpc.carrito.ListaProductos> getVerCarritoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "VerCarrito",
      requestType = grpc.carrito.Empty.class,
      responseType = grpc.carrito.ListaProductos.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<grpc.carrito.Empty,
      grpc.carrito.ListaProductos> getVerCarritoMethod() {
    io.grpc.MethodDescriptor<grpc.carrito.Empty, grpc.carrito.ListaProductos> getVerCarritoMethod;
    if ((getVerCarritoMethod = CarritoServiceGrpc.getVerCarritoMethod) == null) {
      synchronized (CarritoServiceGrpc.class) {
        if ((getVerCarritoMethod = CarritoServiceGrpc.getVerCarritoMethod) == null) {
          CarritoServiceGrpc.getVerCarritoMethod = getVerCarritoMethod =
              io.grpc.MethodDescriptor.<grpc.carrito.Empty, grpc.carrito.ListaProductos>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "VerCarrito"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  grpc.carrito.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  grpc.carrito.ListaProductos.getDefaultInstance()))
              .setSchemaDescriptor(new CarritoServiceMethodDescriptorSupplier("VerCarrito"))
              .build();
        }
      }
    }
    return getVerCarritoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<grpc.carrito.Empty,
      grpc.carrito.Respuesta> getComprarMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Comprar",
      requestType = grpc.carrito.Empty.class,
      responseType = grpc.carrito.Respuesta.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<grpc.carrito.Empty,
      grpc.carrito.Respuesta> getComprarMethod() {
    io.grpc.MethodDescriptor<grpc.carrito.Empty, grpc.carrito.Respuesta> getComprarMethod;
    if ((getComprarMethod = CarritoServiceGrpc.getComprarMethod) == null) {
      synchronized (CarritoServiceGrpc.class) {
        if ((getComprarMethod = CarritoServiceGrpc.getComprarMethod) == null) {
          CarritoServiceGrpc.getComprarMethod = getComprarMethod =
              io.grpc.MethodDescriptor.<grpc.carrito.Empty, grpc.carrito.Respuesta>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Comprar"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  grpc.carrito.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  grpc.carrito.Respuesta.getDefaultInstance()))
              .setSchemaDescriptor(new CarritoServiceMethodDescriptorSupplier("Comprar"))
              .build();
        }
      }
    }
    return getComprarMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CarritoServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CarritoServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CarritoServiceStub>() {
        @java.lang.Override
        public CarritoServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CarritoServiceStub(channel, callOptions);
        }
      };
    return CarritoServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CarritoServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CarritoServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CarritoServiceBlockingStub>() {
        @java.lang.Override
        public CarritoServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CarritoServiceBlockingStub(channel, callOptions);
        }
      };
    return CarritoServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CarritoServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CarritoServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CarritoServiceFutureStub>() {
        @java.lang.Override
        public CarritoServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CarritoServiceFutureStub(channel, callOptions);
        }
      };
    return CarritoServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void listarProductos(grpc.carrito.Empty request,
        io.grpc.stub.StreamObserver<grpc.carrito.ListaProductos> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListarProductosMethod(), responseObserver);
    }

    /**
     */
    default void agregarProducto(grpc.carrito.ProductoRequest request,
        io.grpc.stub.StreamObserver<grpc.carrito.Respuesta> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAgregarProductoMethod(), responseObserver);
    }

    /**
     */
    default void verCarrito(grpc.carrito.Empty request,
        io.grpc.stub.StreamObserver<grpc.carrito.ListaProductos> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVerCarritoMethod(), responseObserver);
    }

    /**
     */
    default void comprar(grpc.carrito.Empty request,
        io.grpc.stub.StreamObserver<grpc.carrito.Respuesta> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getComprarMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service CarritoService.
   */
  public static abstract class CarritoServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return CarritoServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service CarritoService.
   */
  public static final class CarritoServiceStub
      extends io.grpc.stub.AbstractAsyncStub<CarritoServiceStub> {
    private CarritoServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CarritoServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CarritoServiceStub(channel, callOptions);
    }

    /**
     */
    public void listarProductos(grpc.carrito.Empty request,
        io.grpc.stub.StreamObserver<grpc.carrito.ListaProductos> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListarProductosMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void agregarProducto(grpc.carrito.ProductoRequest request,
        io.grpc.stub.StreamObserver<grpc.carrito.Respuesta> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAgregarProductoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void verCarrito(grpc.carrito.Empty request,
        io.grpc.stub.StreamObserver<grpc.carrito.ListaProductos> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVerCarritoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void comprar(grpc.carrito.Empty request,
        io.grpc.stub.StreamObserver<grpc.carrito.Respuesta> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getComprarMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service CarritoService.
   */
  public static final class CarritoServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<CarritoServiceBlockingStub> {
    private CarritoServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CarritoServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CarritoServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public grpc.carrito.ListaProductos listarProductos(grpc.carrito.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListarProductosMethod(), getCallOptions(), request);
    }

    /**
     */
    public grpc.carrito.Respuesta agregarProducto(grpc.carrito.ProductoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAgregarProductoMethod(), getCallOptions(), request);
    }

    /**
     */
    public grpc.carrito.ListaProductos verCarrito(grpc.carrito.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVerCarritoMethod(), getCallOptions(), request);
    }

    /**
     */
    public grpc.carrito.Respuesta comprar(grpc.carrito.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getComprarMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service CarritoService.
   */
  public static final class CarritoServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<CarritoServiceFutureStub> {
    private CarritoServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CarritoServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CarritoServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<grpc.carrito.ListaProductos> listarProductos(
        grpc.carrito.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListarProductosMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<grpc.carrito.Respuesta> agregarProducto(
        grpc.carrito.ProductoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAgregarProductoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<grpc.carrito.ListaProductos> verCarrito(
        grpc.carrito.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVerCarritoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<grpc.carrito.Respuesta> comprar(
        grpc.carrito.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getComprarMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LISTAR_PRODUCTOS = 0;
  private static final int METHODID_AGREGAR_PRODUCTO = 1;
  private static final int METHODID_VER_CARRITO = 2;
  private static final int METHODID_COMPRAR = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LISTAR_PRODUCTOS:
          serviceImpl.listarProductos((grpc.carrito.Empty) request,
              (io.grpc.stub.StreamObserver<grpc.carrito.ListaProductos>) responseObserver);
          break;
        case METHODID_AGREGAR_PRODUCTO:
          serviceImpl.agregarProducto((grpc.carrito.ProductoRequest) request,
              (io.grpc.stub.StreamObserver<grpc.carrito.Respuesta>) responseObserver);
          break;
        case METHODID_VER_CARRITO:
          serviceImpl.verCarrito((grpc.carrito.Empty) request,
              (io.grpc.stub.StreamObserver<grpc.carrito.ListaProductos>) responseObserver);
          break;
        case METHODID_COMPRAR:
          serviceImpl.comprar((grpc.carrito.Empty) request,
              (io.grpc.stub.StreamObserver<grpc.carrito.Respuesta>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getListarProductosMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              grpc.carrito.Empty,
              grpc.carrito.ListaProductos>(
                service, METHODID_LISTAR_PRODUCTOS)))
        .addMethod(
          getAgregarProductoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              grpc.carrito.ProductoRequest,
              grpc.carrito.Respuesta>(
                service, METHODID_AGREGAR_PRODUCTO)))
        .addMethod(
          getVerCarritoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              grpc.carrito.Empty,
              grpc.carrito.ListaProductos>(
                service, METHODID_VER_CARRITO)))
        .addMethod(
          getComprarMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              grpc.carrito.Empty,
              grpc.carrito.Respuesta>(
                service, METHODID_COMPRAR)))
        .build();
  }

  private static abstract class CarritoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CarritoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return grpc.carrito.Carrito.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CarritoService");
    }
  }

  private static final class CarritoServiceFileDescriptorSupplier
      extends CarritoServiceBaseDescriptorSupplier {
    CarritoServiceFileDescriptorSupplier() {}
  }

  private static final class CarritoServiceMethodDescriptorSupplier
      extends CarritoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CarritoServiceMethodDescriptorSupplier(String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (CarritoServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CarritoServiceFileDescriptorSupplier())
              .addMethod(getListarProductosMethod())
              .addMethod(getAgregarProductoMethod())
              .addMethod(getVerCarritoMethod())
              .addMethod(getComprarMethod())
              .build();
        }
      }
    }
    return result;
  }
}
