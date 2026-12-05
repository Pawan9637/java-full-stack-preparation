---------------------------------------------------------------------------------------------
18) How do you implement Pagination and Sorting ?
---------------------------------------------------------------------------------------------

-> In real-time applications, tables can have millions of records

-> Returning ALL records in a single API call is not practical (performance issue, huge response size)

-> So we implement Pagination - returning data in smaller chunks (pages)

-> Spring Data JPA provides built-in support for Pagination and Sorting using:

		Pageable, Page, Sort (from org.springframework.data.domain package)

Ex (Repository)::

	public interface UserRepository extends JpaRepository<User, Long> {
		//JpaRepository already provides findAll(Pageable pageable) by default
	}

Ex (Service/Controller)::

	@GetMapping
	public Page<User> getUsers(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "name") String sortBy) {

		Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

		return userRepository.findAll(pageable);
	}

-> Sample API call:

		GET /api/users?page=0&size=10&sortBy=name

-> Response (Page object) contains:

		1) content        -> actual list of records
		2) totalElements   -> total number of records in DB
		3) totalPages       -> total number of pages
		4) number           -> current page number
		5) size             -> page size

-> We can also sort in Ascending/Descending order:

		Sort.by("name").ascending()
		Sort.by("name").descending()

-> Multiple sort fields:

		Sort.by("name").ascending().and(Sort.by("age").descending())

Interview Answer (Short):
"We implement Pagination and Sorting in Spring Boot using Spring Data JPA's Pageable and Sort classes. We accept page number, page size and sort field as request parameters, create a Pageable object using PageRequest.of(), and pass it to repository's findAll(pageable) method, which returns a Page object containing the data along with metadata like total elements and total pages."
