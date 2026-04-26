
package app.Domain_Backend.security;

import app.Domain_Backend.entities.Role;
import app.Domain_Backend.entities.User;
import app.Domain_Backend.exceptions.EntityNotFoundException;
import app.Domain_Backend.exceptions.ValidationException;

public interface ISecurityDAO {
    User getVerifiedUser(String username, String password) throws ValidationException; // used for login
    User createUser(String username, String password); // used for register
    Role createRole(String role);
    User addUserRole(String username, String roleName) throws EntityNotFoundException;

}