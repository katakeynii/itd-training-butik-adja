export interface ICategory {
  id?: number;
  name?: string;
  color?: string | null;
}

export const defaultValue: Readonly<ICategory> = {};
