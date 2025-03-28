import { Routes } from '@angular/router';
import { ElectronicsComponent } from './electronics/electronics.component';
import { FashionComponent } from './fashion/fashion.component';
import { GroceryComponent } from './grocery/grocery.component';
import { MobilesComponent } from './mobiles/mobiles.component';
import { AppliancesComponent } from './appliances/appliances.component';
import { ErrorComponent } from './error/error.component';

export const routes: Routes = [
    {path:'electronics',component:ElectronicsComponent},
    {path:'fashion',component:FashionComponent},
    {path:'Grocery',component:GroceryComponent},
    {path:'mobiles',component:MobilesComponent},
    {path:'appliances',component:AppliancesComponent},
    {path:'**',component:ErrorComponent}

];
