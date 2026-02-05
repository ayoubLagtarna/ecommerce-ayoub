package fr.alten.productservice.application.port.in;

import fr.alten.productservice.application.usecase.*;

public interface ProductControllerPort extends IGetAllProductsUseCase, IGetProductUseCase, ICreateProductUseCase, IUpdateProductUseCase, IDeleteProductUseCase {
}
