import com.islands.testing.jenkins.Main
import spock.lang.Specification

class BasicTests extends Specification {
    def "succeeding test"() {
        given:
        def x = 5
        def y = 12

        when:
        def z = Main.basicAddition(x,y)

        then:
        z == 17
    }

    def "failing test"() {
        given:
        def x = 5
        def y = 12

        when:
        def z = Main.brokenAddition(x,y)

        then:
        z == 17
    }
}
