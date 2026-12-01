package pnfolder.policy;

import java.util.Collections;
import java.util.Set;
import org.pnfolder.pnlibrary.api.remote.RemotePolicy;
import org.pnfolder.pnlibrary.api.remote.context.RemotePolicyContext;
import org.pnfolder.pnlibrary.api.remote.result.RemotePolicyResult;

/** Удалённая политика PnCaptcha: запрещает запуск только версий из списка BLOCKED, остальным разрешает. */
public final class PnCaptchaPolicy implements RemotePolicy {

    /** Версии с серьёзной ошибкой. Добавьте сюда версию, и плагин этой версии не запустится. */
    private static final Set<String> BLOCKED = Collections.emptySet();

    @Override
    public RemotePolicyResult check(RemotePolicyContext context) {
        String version = context.getProduct().getVersion();
        if (BLOCKED.contains(version)) {
            return RemotePolicyResult.deny("Версия " + version + " PnCaptcha заблокирована издателем: обновитесь через /pn update.");
        }
        return RemotePolicyResult.allow();
    }
}
