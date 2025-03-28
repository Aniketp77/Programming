import { Routes } from '@angular/router';
import { RegisterComponent } from './register/register.component';
import { DisplayComponent } from './display/display.component';
import { AboutComponent } from './about/about.component';
import { ContactComponent } from './contact/contact.component';

export const routes: Routes = [

    {path:'register',component:RegisterComponent},
    {path:'display',component:DisplayComponent},
    {path:'about',component:AboutComponent},
    {path:'contact',component:ContactComponent}
];
