package fr.alten.productservice.application.port.out;

import fr.alten.productservice.application.usecase.*;

public interface ProductRepositoryPort extends IGetAllProductsUseCase , IGetProductUseCase , ICreateProductUseCase , IUpdateProductUseCase , IDeleteProductUseCase {
}
