import { ICategory } from 'app/shared/model/category.model';

export interface IProduct {
  id?: number;
  name?: string | null;
  price?: number | null;
  description?: string | null;
  category?: ICategory | null;
}

export const defaultValue: Readonly<IProduct> = {};
