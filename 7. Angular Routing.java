Angular Routing

	- Angular Routing is a mechanism that allows navigation between different views/components in a Single Page Application (SPA) without reloading the page.

	Basic Example:

		const routes: Routes = [
		  { path: 'home', component: HomeComponent },
		  { path: 'about', component: AboutComponent }
		];

		<a routerLink="/home">Home</a>
		<router-outlet></router-outlet>

	=> Key Concepts

		1. Routes

			- Define URL paths and map them to components

		2. RouterModule

			- Registers routing configuration in the app

			RouterModule.forRoot(routes)

		3. routerLink

			- Used for navigation in HTML

		4. router-outlet

			- Placeholder where components are loaded

	=> Lazy Loading (Important)

		- Load modules only when the route is accessed to improve performance.

		Example: 

			{
			  path: 'admin',
			  loadChildren: () => import('./admin/admin.module')
			    .then(m => m.AdminModule)
			}

	=> Route Guards

		- Used to control access to routes (e.g., authentication)

		Examples;

			- AuthGuard
			- CanActivate

	=> Common Follow-Up Questions

		1. Difference between routerLink and href

			- routerLink avoids page reload, href reloads page.
			