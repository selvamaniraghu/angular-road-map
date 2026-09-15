Angular System Design Question

	1. Feature modules

		- Feature modules are Angular modules used to organize related components, services, and functionality into a specific feature of the application.

		- They can also be lazy-loaded to improve performance.

		- Feature module = module for a specific feature.

		Simple Idea:

			👉 Instead of one big app
			👉 Split into smaller modules (features)

		Example:

			- User Module
			- Admin Module
			- Product Module

				@NgModule({
				  declarations: [UserComponent],
				  imports: [CommonModule]
				})
				export class UserModule {}

		Key Features:

			- Organizes code by feature
			- Improves scalability
			- Supports lazy loading
			- Keeps app maintainable

		Types of Modules (Quick Context)

			- Root Module → AppModule
			- Feature Module → specific feature
			- Shared Module → reusable components
			- Core Module → singleton services

		Why use feature modules?

			- To organize large applications and improve scalability.

		What is lazy loading in feature modules?

			- Loading modules only when required.

	=> Shared module

		- A shared module is an Angular module used to store reusable components, directives, and pipes that can be used across multiple modules.

		- It help to reduce code duplication and improve maintainability.

		- Shared module = reusable UI components.

		Simple Idea:

			👉 Common things used in many places
			👉 Put them in one module
			👉 Reuse everywhere

		Example:

			@NgModule({
			  declarations: [HeaderComponent, FooterComponent],
			  imports: [CommonModule],
			  exports: [HeaderComponent, FooterComponent]
			})
			export class SharedModule {}

		Key Features:

			- Reusable components (header, footer)
			- Common directives & pipes
			- Avoid code duplication
			- Easy maintenance

		Important Rule:

			Do NOT provide services here (Shared module can be imported multiple times → may create multiple instances)

		Why not provide services in shared module?

			- It may create multiple instances instead of singleton.

	=> Core module

		- A core module is an Angular module used to store singleton services and global configurations that are used across the entire application.

		- It is typically imported in the root module to ensure a single instance of services.

		- Core module = singleton services used app-wide.

		Simple Idea:

			👉 Things needed only once in the app
			👉 Put them in Core Module

		Examples:

			- Auth service
			- API service
			- Interceptors
			- Global config

			@NgModule({
			  providers: [AuthService, ApiService]
			})
			export class CoreModule {}

		Key Features:

			- Contains singleton services
			- Loaded only once (in AppModule)
			- Used for global logic
			- Avoids multiple instances

		Important Rule:

			- Import CoreModule only in AppModule

				Do NOT import in feature modules

			- Otherwise multiple instances of services will be created

		Core vs Shared Module

			| Feature  | Core Module     | Shared Module     |
			| -------- | --------------- | ----------------- |
			| Purpose  | Global services | Reusable UI       |
			| Import   | Once            | Multiple times    |
			| Contains | Services        | Components, pipes |

		Why only once?

			To maintain single instance (singleton pattern).

		What happens if imported multiple times?

			Multiple service instances → bugs.

			

