Angular Services & Dependency Injection

	=> Angular Services

		- A service is a class used to handle business logic, API calls, and data sharing across components.

		=> Example

			@Injectable({ providedIn: 'root' })
			export class UserService {
			  getUsers() {
			    return ['John', 'Tony'];
			  }
			}

		=> Key Points

			- Reusable logic
 			- Shared across components
			- Keeps components clean

	=> Dependency Injection (DI)

		- Dependency Injection is a design pattern where Angular automatically provides required dependencies (like services) to components.

		=> Example

			constructor(private userService: UserService) {}

			- Angular creates and injects UserService automatically.

			Why Use DI?

				- Loose coupling
				- Better testing
				- Cleaner code